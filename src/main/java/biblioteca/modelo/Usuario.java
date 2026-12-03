package biblioteca.modelo;

import biblioteca.excecao.BibliotecaException;

/** Usuário da biblioteca. Os dados são validados na criação. */
public class Usuario {

    private final String matricula;
    private final String nome;
    private final String email;

    public Usuario(String matricula, String nome, String email) throws BibliotecaException {
        if (matricula == null || matricula.isBlank()) {
            throw new BibliotecaException("A matrícula é obrigatória.");
        }
        if (nome == null || nome.isBlank()) {
            throw new BibliotecaException("O nome é obrigatório.");
        }
        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new BibliotecaException("E-mail inválido: " + email);
        }
        this.matricula = matricula.trim();
        this.nome = nome.trim();
        this.email = email.trim().toLowerCase();
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return nome + " (" + matricula + ")";
    }
}
