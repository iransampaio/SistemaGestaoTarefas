import models.User;
import models.Task;
import models.TaskFactory;
import models.EmailNotificador;
import repositories.TaskRepositoryFake;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Sistema (Com Observer e Factory) ---");
        
        User usuario = new User(1, "Joao", "joao@email.com", "123456");
        
        // --- USO DO PADRÃO FACTORY ---
        // A criação da tarefa agora é feita pela Fábrica
        Task tarefa = TaskFactory.criarTarefa(1, "Implementar Login", "Criar tela de login");
        
        // --- USO DO PADRÃO OBSERVER ---
        EmailNotificador notificador = new EmailNotificador("gerente@empresa.com");
        tarefa.adicionarObservador(notificador);
        
        // Mudando o status (Dispara o Observer)
        tarefa.setStatus("Em Andamento");
        
        System.out.println("--- Fim do teste ---");
    }
}