package ra.demo.taskmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.taskmanagement.model.Task;
import ra.demo.taskmanagement.model.User;
import ra.demo.taskmanagement.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    public Task createTask(Task newTask) {
        User user = userService.findUserById(newTask.getAssignedTo().intValue());
        if (user == null) {
            return null;
        }
        taskRepository.save(newTask);
        return newTask;
    }
}
