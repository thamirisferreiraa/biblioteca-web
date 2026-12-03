package biblioteca.servico;

import biblioteca.excecao.BibliotecaException;
import biblioteca.modelo.Biblioteca;
import biblioteca.modelo.EBook;
import biblioteca.modelo.Emprestimo;
import biblioteca.modelo.Item;
import biblioteca.modelo.Livro;
import biblioteca.modelo.Usuario;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Camada de serviço: única porta de entrada para os servlets.
 * Concentra o estado da aplicação (em memória) e coordena o modelo.
 * Os métodos são synchronized porque servlets atendem requisições em paralelo.
 */
public class BibliotecaService {

    private static final BibliotecaService INSTANCIA = new BibliotecaService();

    private final Biblioteca biblioteca;
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    private BibliotecaService() {
        try {
            this.biblioteca = new Biblioteca("Biblioteca Central");
        } catch (BibliotecaException e) {
            throw new IllegalStateException("Falha ao criar a biblioteca", e);
        }
    }

    public static BibliotecaService getInstancia() {
        return INSTANCIA;
    }

    // ----- Itens -----

    public synchronized void cadastrarLivro(String codigo, String titulo, String autor, int ano)
            throws BibliotecaException {
        biblioteca.adicionarItem(new Livro(codigo, titulo, autor, ano));
    }

    public synchronized void cadastrarEBook(String codigo, String titulo, String formato, int ano)
            throws BibliotecaException {
        biblioteca.adicionarItem(new EBook(codigo, titulo, formato, ano));
    }

    public synchronized List<Item> listarItens() {
        return biblioteca.listarItens();
    }

    // ----- Usuários -----

    public synchronized void cadastrarUsuario(String matricula, String nome, String email)
            throws BibliotecaException {
        if (usuarios.containsKey(matricula)) {
            throw new BibliotecaException("Já existe um usuário com a matrícula " + matricula + ".");
        }
        Usuario usuario = new Usuario(matricula, nome, email);
        usuarios.put(usuario.getMatricula(), usuario);
    }

    public synchronized List<Usuario> listarUsuarios() {
        return List.copyOf(usuarios.values());
    }

    // ----- Empréstimos -----

    public synchronized Emprestimo emprestar(String matricula, String codigoItem, LocalDate data)
            throws BibliotecaException {
        Usuario usuario = usuarios.get(matricula);
        if (usuario == null) {
            throw new BibliotecaException("Selecione um usuário válido.");
        }
        return biblioteca.emprestar(usuario, codigoItem, data);
    }

    public synchronized Emprestimo devolver(String codigoItem, LocalDate data) throws BibliotecaException {
        return biblioteca.devolver(codigoItem, data);
    }

    public synchronized List<Emprestimo> listarEmprestimos() {
        return biblioteca.listarEmprestimos();
    }
}
