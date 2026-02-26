package sn.isi.l3gl.core.task_core.service;

import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.task_core.entity.Task;
import sn.isi.l3gl.core.task_core.enums.TaskStatus;
import sn.isi.l3gl.core.task_core.repository.TaskRepository;
import java.util.List;
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(String title, String description) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(TaskStatus.TODO);
        return taskRepository.save(task);
    }



    public List<Task> listTasks() {
        return taskRepository.findAll();
    }


    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche introuvable avec l'id : " + id));
        task.setStatus(newStatus);
        return taskRepository.save(task);
    }


    public long countCompletedTasks() {
        return taskRepository.findByStatus(TaskStatus.DONE).size();
    }
}




