package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Associação entre um Usuario e um Item, com datas e cálculo de atraso e multa.
 * A multa é delegada ao próprio item (polimorfismo).
 */
public class Emprestimo {

    private final Usuario usuario;
    private final Item item;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(Usuario usuario, Item item, LocalDate dataEmprestimo) throws BibliotecaException {
        if (usuario == null) {
            throw new BibliotecaException("Selecione um usuário para o empréstimo.");
        }
        if (item == null) {
            throw new BibliotecaException("Selecione um item para o empréstimo.");
        }
        if (dataEmprestimo == null) {
            throw new BibliotecaException("A data do empréstimo é obrigatória.");
        }
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataEmprestimo.plusDays(item.getPrazoDias());
    }

    public void registrarDevolucao(LocalDate data) throws BibliotecaException {
        if (dataDevolucao != null) {
            throw new BibliotecaException("Este empréstimo já foi devolvido.");
        }
        if (data == null || data.isBefore(dataEmprestimo)) {
            throw new BibliotecaException("A data de devolução não pode ser anterior ao empréstimo.");
        }
        this.dataDevolucao = data;
    }

    public boolean isAberto() {
        return dataDevolucao == null;
    }

    /** Dias de atraso considerando a devolução (se houver) ou a data de referência. */
    public int diasAtraso(LocalDate referencia) {
        LocalDate fim = (dataDevolucao != null) ? dataDevolucao : referencia;
        long dias = ChronoUnit.DAYS.between(dataPrevista, fim);
        return (int) Math.max(0, dias);
    }

    public double calcularMulta(LocalDate referencia) {
        return item.calcularMulta(diasAtraso(referencia));
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Item getItem() {
        return item;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }
}
