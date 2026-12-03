package biblioteca.web;

import biblioteca.excecao.BibliotecaException;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Leitura e validação dos parâmetros do formulário.
 * Converte texto em tipos Java e lança BibliotecaException com mensagem clara em caso de erro.
 */
public final class Parametros {

    private Parametros() {
    }

    /** Texto sem espaços nas extremidades; vazio se o parâmetro não existir. */
    public static String texto(HttpServletRequest req, String nome) {
        String valor = req.getParameter(nome);
        return valor == null ? "" : valor.trim();
    }

    public static int inteiro(HttpServletRequest req, String nome) throws BibliotecaException {
        String valor = texto(req, nome);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new BibliotecaException("O campo \"" + nome + "\" deve ser um número inteiro.");
        }
    }

    /** Data no formato aaaa-mm-dd. Se vazia, usa a data de hoje. */
    public static LocalDate data(HttpServletRequest req, String nome) throws BibliotecaException {
        String valor = texto(req, nome);
        if (valor.isEmpty()) {
            return LocalDate.now();
        }
        try {
            return LocalDate.parse(valor);
        } catch (DateTimeParseException e) {
            throw new BibliotecaException("Data inválida no campo \"" + nome + "\".");
        }
    }
}
