package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

/**
 * E-book: prazo de 7 dias, multa de R$ 0,50 por dia limitada a R$ 10,00.
 * A regra de multa é diferente da do livro físico, o que demonstra polimorfismo.
 */
public class EBook extends Item {

    private static final int PRAZO_DIAS = 7;
    private static final double MULTA_POR_DIA = 0.50;
    private static final double MULTA_MAXIMA = 10.00;

    private final String formato;

    public EBook(String codigo, String titulo, String formato, int anoPublicacao) throws BibliotecaException {
        super(codigo, titulo, anoPublicacao);
        if (formato == null || formato.isBlank()) {
            throw new BibliotecaException("O formato do e-book é obrigatório (ex.: PDF, EPUB).");
        }
        this.formato = formato.trim().toUpperCase();
    }

    public String getFormato() {
        return formato;
    }

    @Override
    public String getTipo() {
        return "E-book";
    }

    @Override
    public int getPrazoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return Math.min(diasAtraso * MULTA_POR_DIA, MULTA_MAXIMA);
    }
}
