package br.ufrn.imd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class MatriculaTest {
	private Discente discente;
	private Turma turma;
	private Matricula matricula;
	
	@BeforeEach
	void setUp() {
		discente = new Discente();
		turma = new Turma(new Docente(), new Disciplina());
		matricula = new Matricula(discente, turma);
	}
	
    @Test
    @DisplayName("Deve calcular corretamente a média das notas e arredondar o resultado para duas casas decimais")
    void calcularMediaParcialComNotasDecimaisDeveArredondar() {
        matricula.cadastrarNota1(new BigDecimal("8.5"));
        matricula.cadastrarNota2(new BigDecimal("7.2"));
        matricula.cadastrarNota3(new BigDecimal("9.1")); 
        
        assertEquals(new BigDecimal("8.27"), matricula.calcularMediaParcial());
    }
    
    @Test
    @DisplayName("Deve lançar IllegalArgumentException ao tentar cadastrar nota com valor maior que 10")
    void cadastrarNotaComValorMaiorQue10DeveLancarExcecao() {
        BigDecimal notaInvalida = new BigDecimal("10.1");
        assertThrows(IllegalArgumentException.class, () -> matricula.cadastrarNota1(notaInvalida));
    }
    
    @Test
    @DisplayName("Deve lançar IllegalArgumentException ao tentar cadastrar frequência com valor negativo")
    void cadastrarFrequenciaComValorNegativoDeveLancarExcecao() {
        assertThrows(IllegalArgumentException.class, () -> matricula.cadastrarFrequencia(-1));
    }
    
    @ParameterizedTest
    @CsvSource({
        "'7.0', '7.0', '8.0', 80, APR",     
        "'6.0', '6.0', '6.0', 75, APR",     
        "'5.0', '5.0', '5.0', 90, REC",     
        "'7.0', '8.0', '3.9', 85, REC",     
        "'2.0', '3.0', '3.5', 80, REP",     
        "'8.0', '8.0', '8.0', 74, REPF",    
        "'2.0', '2.0', '2.0', 50, REPMF"   
    })
    @DisplayName("Deve atribuir o status de aprovação corretamente para diferentes combinações de notas e frequência")
    void consolidarParcialmenteTesteEmVariosCenarios(String n1, String n2, String n3, int frequencia, StatusAprovacao statusEsperado) {
        matricula.cadastrarNota1(new BigDecimal(n1));
        matricula.cadastrarNota2(new BigDecimal(n2));
        matricula.cadastrarNota3(new BigDecimal(n3));
        matricula.cadastrarFrequencia(frequencia);
        
        matricula.consolidarParcialmente();
        
        assertEquals(statusEsperado, matricula.getStatus());
    }
}
