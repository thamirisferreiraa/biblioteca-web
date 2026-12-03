package biblioteca.modelo;

/**
 * Contrato para itens que podem ser emprestados.
 * Cada tipo de item define seu próprio prazo e sua própria regra de multa.
 */
public interface Emprestavel {

    /** Prazo do empréstimo, em dias. */
    int getPrazoDias();

    /** Valor da multa para o número de dias de atraso informado. */
    double calcularMulta(int diasAtraso);
}
