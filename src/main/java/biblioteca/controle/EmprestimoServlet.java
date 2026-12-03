package biblioteca.controle;

import biblioteca.excecao.BibliotecaException;
import biblioteca.modelo.Emprestimo;
import biblioteca.servico.BibliotecaService;
import biblioteca.web.EmprestimoBean;
import biblioteca.web.Parametros;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Controlador de empréstimos: lista, empresta e devolve. */
@WebServlet("/emprestimos")
public class EmprestimoServlet extends HttpServlet {

    private final BibliotecaService servico = BibliotecaService.getInstancia();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        LocalDate hoje = LocalDate.now();
        List<EmprestimoBean> beans = new ArrayList<>();
        for (Emprestimo e : servico.listarEmprestimos()) {
            beans.add(EmprestimoBean.de(e, hoje));
        }
        req.setAttribute("emprestimos", beans);
        req.setAttribute("usuarios", servico.listarUsuarios());
        req.setAttribute("itens", servico.listarItens());
        req.getRequestDispatcher("/WEB-INF/jsp/emprestimos.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String acao = Parametros.texto(req, "acao");
            if ("emprestar".equals(acao)) {
                servico.emprestar(
                        Parametros.texto(req, "matricula"),
                        Parametros.texto(req, "codigoItem"),
                        Parametros.data(req, "dataEmprestimo"));
                req.setAttribute("mensagem", "Empréstimo registrado.");
            } else if ("devolver".equals(acao)) {
                Emprestimo e = servico.devolver(
                        Parametros.texto(req, "codigoItem"),
                        Parametros.data(req, "dataDevolucao"));
                String multa = EmprestimoBean.de(e, e.getDataDevolucao()).getMulta();
                req.setAttribute("mensagem", "Devolução registrada. Multa: " + multa + ".");
            } else {
                throw new BibliotecaException("Ação desconhecida.");
            }
        } catch (BibliotecaException e) {
            req.setAttribute("erro", e.getMessage());
        }
        doGet(req, resp);
    }
}
