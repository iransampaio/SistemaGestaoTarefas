package repositories;
import models.Task;

public interface ITaskRepository {
    void salvar(Task task);
    Task buscarPorId(int id);
}