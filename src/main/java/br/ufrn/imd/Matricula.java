package br.ufrn.imd;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Matricula {
	private final Discente discente;

	private final Turma turma;

	private BigDecimal nota1;

	private BigDecimal nota2;

	private BigDecimal nota3;

	private Integer frequencia;

	private StatusAprovacao status;

	Matricula(Discente discente, Turma turma) {
		this.discente = discente;
		this.turma = turma;
	}

	public BigDecimal getNota1() {
		return nota1;
	}

	public void cadastrarNota1(BigDecimal nota1) {
		validarNota(nota1);
		this.nota1 = nota1;
	}

	public BigDecimal getNota2() {
		return nota2;
	}

	public void cadastrarNota2(BigDecimal nota2) {
		validarNota(nota2);
		this.nota2 = nota2;
	}

	public BigDecimal getNota3() {
		return nota3;
	}

	public void cadastrarNota3(BigDecimal nota3) {
		validarNota(nota3);
		this.nota3 = nota3;
	}

	public Integer getFrequencia() {
		return frequencia;
	}

	public void cadastrarFrequencia(Integer frequencia) {
		if (frequencia == null || frequencia < 0 || frequencia > 100) {
			throw new IllegalArgumentException("A frequência deve está entre 0% e 100%");
		}
		this.frequencia = frequencia;
	}

	public Discente getDiscente() {
		return discente;
	}

	public Turma getTurma() {
		return turma;
	}

	public BigDecimal calcularMediaParcial() {
		BigDecimal nota1Considerada = (this.nota1 != null) ? this.nota1 : BigDecimal.ZERO;
		BigDecimal nota2Considerada = (this.nota2 != null) ? this.nota2 : BigDecimal.ZERO;
		BigDecimal nota3Considerada = (this.nota3 != null) ? this.nota3 : BigDecimal.ZERO;

		BigDecimal somaDasNotas  = nota1Considerada.add(nota2Considerada).add(nota3Considerada);
		BigDecimal divisor = new BigDecimal("3");

		return somaDasNotas.divide(divisor, 2, RoundingMode.HALF_UP);
	}

	public void consolidarParcialmente() {
		// TODO Implementar aqui a lógica de consolidação parcial

		BigDecimal media = calcularMediaParcial();
		boolean atingiuFrequenciaMinima = (this.frequencia != null && this.frequencia >= 75);

		if (!atingiuFrequenciaMinima) {
			if (media.compareTo(new BigDecimal("3.0")) < 0) {
				this.setStatus(StatusAprovacao.REPMF);
			} else {
				this.setStatus(StatusAprovacao.REPF);
			}
		} else {
			if (media.compareTo(new BigDecimal("3.0")) < 0) {
				this.setStatus(StatusAprovacao.REP);
			} else if (media.compareTo(new BigDecimal("6.0")) >= 0
					&& !temAlgumaNotaInferiorAQuatro(new BigDecimal("4.0"))) {
				this.setStatus(StatusAprovacao.APR);
			} else {
				this.setStatus(StatusAprovacao.REC);
			}
		}
	}

	private void validarNota(BigDecimal nota) {
		if (nota == null || nota.compareTo(BigDecimal.ZERO) < 0 || nota.compareTo(new BigDecimal("10.0")) > 0) {
			throw new IllegalArgumentException("A nota deve ser um valor entre 0.0 e 10.0.");
		}
	}

	private boolean temAlgumaNotaInferiorAQuatro(BigDecimal valor) {
		return (nota1 != null && nota1.compareTo(valor) < 0) || (nota2 != null && nota2.compareTo(valor) < 0)
				|| (nota3 != null && nota3.compareTo(valor) < 0);
	}

    public StatusAprovacao getStatus() {
		return status;
	}

	private void setStatus(StatusAprovacao status) {
		this.status = status;
	}
}