package models;

public class User {
    private int id;
    private String nome;
    private String email;
    private String senha;

    public User(int id, String nome, String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public boolean login(String senhaCandidata) {
        return this.senha.equals(senhaCandidata);
    }

    public void criarTarefa() {
        System.out.println("O usuário " + this.nome + " está criando uma tarefa...");
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}