package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

/** Livro físico: prazo de 14 dias e multa de R$ 2,00 por dia de atraso. */
public class Livro extends Item {

    private static final int PRAZO_DIAS = 14;
    private static final double MULTA_POR_DIA = 2.00;

    private final String autor;

    public Livro(String codigo, String titulo, String autor, int anoPublicacao) throws BibliotecaException {
        super(codigo, titulo, anoPublicacao);
        if (autor == null || autor.isBlank()) {
            throw new BibliotecaException("O autor é obrigatório.");
        }
        this.autor = autor.trim();
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String getTipo() {
        return "Livro físico";
    }

    @Override
    public int getPrazoDias() {
        return PRAZO_DIAS;
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso <= 0 ? 0.0 : diasAtraso * MULTA_POR_DIA;
    }
}
