package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Agregado principal. Composição: o acervo e os empréstimos são criados e
 * mantidos dentro da biblioteca; fora dela não têm existência própria.
 * Expõe apenas cópias imutáveis das listas internas.
 */
public class Biblioteca {

    private final String nome;
    private final Map<String, Item> acervo = new LinkedHashMap<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public Biblioteca(String nome) throws BibliotecaException {
        if (nome == null || nome.isBlank()) {
            throw new BibliotecaException("O nome da biblioteca é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarItem(Item item) throws BibliotecaException {
        if (item == null) {
            throw new BibliotecaException("Item inválido.");
        }
        if (acervo.containsKey(item.getCodigo())) {
            throw new BibliotecaException("Já existe um item com o código " + item.getCodigo() + ".");
        }
        acervo.put(item.getCodigo(), item);
    }

    public Item buscarItem(String codigo) throws BibliotecaException {
        Item item = (codigo == null) ? null : acervo.get(codigo.trim());
        if (item == null) {
            throw new BibliotecaException("Item não encontrado: " + codigo);
        }
        return item;
    }

    public List<Item> listarItens() {
        return List.copyOf(acervo.values());
    }

    public boolean estaEmprestado(Item item) {
        return emprestimos.stream().anyMatch(e -> e.isAberto() && e.getItem() == item);
    }

    public Emprestimo emprestar(Usuario usuario, String codigoItem, LocalDate data) throws BibliotecaException {
        Item item = buscarItem(codigoItem);
        if (estaEmprestado(item)) {
            throw new BibliotecaException("O item \"" + item.getTitulo() + "\" já está emprestado.");
        }
        Emprestimo emprestimo = new Emprestimo(usuario, item, data);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public Emprestimo devolver(String codigoItem, LocalDate data) throws BibliotecaException {
        Item item = buscarItem(codigoItem);
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.isAberto() && e.getItem() == item)
                .findFirst()
                .orElseThrow(() -> new BibliotecaException("Não há empréstimo aberto para este item."));
        emprestimo.registrarDevolucao(data);
        return emprestimo;
    }

    public List<Emprestimo> listarEmprestimos() {
        return List.copyOf(emprestimos);
    }
}
