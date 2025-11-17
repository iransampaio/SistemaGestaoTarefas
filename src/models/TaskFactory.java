package models;

public class TaskFactory {
    
    // Padrão Factory: Cria objetos Task de forma centralizada
    public static Task criarTarefa(int id, String titulo, String descricao) {
        return new Task(id, titulo, descricao);
    }
}