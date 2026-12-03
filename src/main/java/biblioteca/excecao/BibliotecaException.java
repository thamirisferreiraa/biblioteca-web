package biblioteca.excecao;

/**
 * Exceção de regra de negócio e de validação da biblioteca.
 * Checada (extends Exception) para obrigar o tratamento no controlador.
 */
public class BibliotecaException extends Exception {

    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
}
