package models;

public class EmailNotificador implements Observer {
    private String emailUsuario;

    public EmailNotificador(String email) {
        this.emailUsuario = email;
    }

    @Override
    public void update(String mensagem) {
        System.out.println("[EMAIL para " + emailUsuario + "]: " + mensagem);
    }
}