package biblioteca.controle;

import biblioteca.excecao.BibliotecaException;
import biblioteca.servico.BibliotecaService;
import biblioteca.web.Parametros;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Controlador de itens do acervo: lista e cadastra livros e e-books. */
@WebServlet("/itens")
public class ItemServlet extends HttpServlet {

    private final BibliotecaService servico = BibliotecaService.getInstancia();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("itens", servico.listarItens());
        req.getRequestDispatcher("/WEB-INF/jsp/itens.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String tipo = Parametros.texto(req, "tipo");
            String codigo = Parametros.texto(req, "codigo");
            String titulo = Parametros.texto(req, "titulo");
            int ano = Parametros.inteiro(req, "ano");

            if ("livro".equals(tipo)) {
                servico.cadastrarLivro(codigo, titulo, Parametros.texto(req, "autor"), ano);
            } else if ("ebook".equals(tipo)) {
                servico.cadastrarEBook(codigo, titulo, Parametros.texto(req, "formato"), ano);
            } else {
                throw new BibliotecaException("Escolha o tipo do item.");
            }
            req.setAttribute("mensagem", "Item cadastrado com sucesso.");
        } catch (BibliotecaException e) {
            // Erro de validação: informa o usuário e volta à listagem na mesma página.
            req.setAttribute("erro", e.getMessage());
        }
        doGet(req, resp);
    }
}
