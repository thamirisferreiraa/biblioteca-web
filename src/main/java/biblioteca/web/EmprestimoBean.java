package biblioteca.web;

import biblioteca.modelo.Emprestimo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * JavaBean de apresentação: dados já formatados para a JSP exibir.
 * A JSP acessa as propriedades com EL (${e.titulo}), sem conhecer o modelo.
 */
public class EmprestimoBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String usuario;
    private String titulo;
    private String tipoItem;
    private String dataEmprestimo;
    private String dataPrevista;
    private String dataDevolucao;
    private String situacao;
    private int diasAtraso;
    private String multa;

    public EmprestimoBean() {
    }

    /** Converte o objeto do modelo em bean de apresentação. */
    public static EmprestimoBean de(Emprestimo e, LocalDate referencia) {
        EmprestimoBean bean = new EmprestimoBean();
        bean.setUsuario(e.getUsuario().getNome());
        bean.setTitulo(e.getItem().getTitulo());
        bean.setTipoItem(e.getItem().getTipo());
        bean.setDataEmprestimo(FORMATO.format(e.getDataEmprestimo()));
        bean.setDataPrevista(FORMATO.format(e.getDataPrevista()));
        bean.setDataDevolucao(e.getDataDevolucao() == null ? "-" : FORMATO.format(e.getDataDevolucao()));
        bean.setSituacao(e.isAberto() ? "Em aberto" : "Devolvido");
        bean.setDiasAtraso(e.diasAtraso(referencia));
        bean.setMulta(String.format(new Locale("pt", "BR"), "R$ %.2f", e.calcularMulta(referencia)));
        return bean;
    }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTipoItem() { return tipoItem; }
    public void setTipoItem(String tipoItem) { this.tipoItem = tipoItem; }

    public String getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(String dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public String getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(String dataPrevista) { this.dataPrevista = dataPrevista; }

    public String getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(String dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public int getDiasAtraso() { return diasAtraso; }
    public void setDiasAtraso(int diasAtraso) { this.diasAtraso = diasAtraso; }

    public String getMulta() { return multa; }
    public void setMulta(String multa) { this.multa = multa; }
}
