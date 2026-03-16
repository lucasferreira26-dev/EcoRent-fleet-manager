package model;

public class Usuario {
    private static int contador = 0;

    private int id;
    private String nome;
    private String telefone;
    private String email;

    public Usuario(String nome, String telefone, String email) {
        this.id = ++contador;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
