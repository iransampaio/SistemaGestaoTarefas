package repositories;
import models.Task;

public class TaskRepositoryFake implements ITaskRepository {
    public void salvar(Task task) {
        System.out.println("Salvando tarefa no banco de dados (Fake): " + task.getTitulo());
    }

    public Task buscarPorId(int id) {
        return new Task(id, "Tarefa Teste", "Descrição Teste");
    }
}