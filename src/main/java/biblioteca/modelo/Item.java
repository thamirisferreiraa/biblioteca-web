package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

import java.time.Year;

/**
 * Classe abstrata que representa qualquer item do acervo.
 * Guarda os atributos comuns; cada subclasse define o tipo e as regras próprias.
 */
public abstract class Item implements Emprestavel {

    private final String codigo;
    private final String titulo;
    private final int anoPublicacao;

    protected Item(String codigo, String titulo, int anoPublicacao) throws BibliotecaException {
        if (codigo == null || codigo.isBlank()) {
            throw new BibliotecaException("O código do item é obrigatório.");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new BibliotecaException("O título é obrigatório.");
        }
        if (anoPublicacao < 1450 || anoPublicacao > Year.now().getValue()) {
            throw new BibliotecaException("Ano de publicação inválido: " + anoPublicacao + ".");
        }
        this.codigo = codigo.trim();
        this.titulo = titulo.trim();
        this.anoPublicacao = anoPublicacao;
    }

    /** Nome do tipo de item, definido por cada subclasse. */
    public abstract String getTipo();

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    @Override
    public String toString() {
        return getTipo() + " [" + codigo + "] " + titulo;
    }
}
