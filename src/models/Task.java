package models;

import java.util.ArrayList;
import java.util.List;

public class Task {
    private int id;
    private String titulo;
    private String descricao;
    private String status;
    private User responsavel;
    
    private List<Observer> observadores = new ArrayList<>();

    public Task(int id, String titulo, String descricao) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "Pendente";
    }

    public void adicionarObservador(Observer obs) {
        this.observadores.add(obs);
    }

    private void notificarObservadores() {
        for (Observer obs : observadores) {
            obs.update("A tarefa '" + this.titulo + "' mudou de status para: " + this.status);
        }
    }

    public void setStatus(String novoStatus) {
        this.status = novoStatus;
        System.out.println("--- Alterando status no sistema ---");
        notificarObservadores();
    }

    public void atribuirResponsavel(User usuario) {
        this.responsavel = usuario;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public String getStatus() {
        return status;
    }
    
    public User getResponsavel() {
        return responsavel;
    }
}