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

/** Controlador de usuários: lista e cadastra. */
@WebServlet("/usuarios")
public class UsuarioServlet extends HttpServlet {

    private final BibliotecaService servico = BibliotecaService.getInstancia();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("usuarios", servico.listarUsuarios());
        req.getRequestDispatcher("/WEB-INF/jsp/usuarios.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            servico.cadastrarUsuario(
                    Parametros.texto(req, "matricula"),
                    Parametros.texto(req, "nome"),
                    Parametros.texto(req, "email"));
            req.setAttribute("mensagem", "Usuário cadastrado com sucesso.");
        } catch (BibliotecaException e) {
            req.setAttribute("erro", e.getMessage());
        }
        doGet(req, resp);
    }
}
