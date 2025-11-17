package controllers;
import models.Task;
import repositories.ITaskRepository;

public class TaskController {
    private final ITaskRepository taskRepository;

    public TaskController(ITaskRepository repository) {
        this.taskRepository = repository;
    }

    public void criarNovaTarefa(String titulo, String descricao) {
        Task novaTarefa = new Task(0, titulo, descricao);
        this.taskRepository.salvar(novaTarefa);
    }
}