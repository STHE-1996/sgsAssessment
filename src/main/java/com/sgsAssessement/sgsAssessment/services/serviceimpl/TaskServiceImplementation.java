package com.sgsAssessement.sgsAssessment.services.serviceimpl;

import com.sgsAssessement.sgsAssessment.enums.TaskStatus;
import com.sgsAssessement.sgsAssessment.model.Task;
import com.sgsAssessement.sgsAssessment.model.User;
import com.sgsAssessement.sgsAssessment.repository.TaskRepository;
import com.sgsAssessement.sgsAssessment.repository.UserRepository;
import com.sgsAssessement.sgsAssessment.request.TaskRequest;
import com.sgsAssessement.sgsAssessment.request.UpdateTaskRequest;
import com.sgsAssessement.sgsAssessment.services.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.*;

@Service
public class TaskServiceImplementation implements TaskService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    private static final Set<String> generatedNumbers = new HashSet<>();
    private static final Random random = new Random();

    @Override
    public Task createTaskRecord(TaskRequest request) throws ChangeSetPersister.NotFoundException {
        User user = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(ChangeSetPersister.NotFoundException::new);

        Task task = new Task();
        String uniqueId = generateUniqueNumber();

        task.setId(uniqueId);
        task.setTaskId(uniqueId);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(TaskStatus.NEW);
        task.setCreatedDate(LocalDate.now());
        task.setDueDate(LocalDate.parse(request.getDueDate()));
        task.setUser(user);

        // Save task
        Task savedTask = taskRepository.save(task);

        // Add task to user list
        user.getListOfTask().add(savedTask);
        userRepository.save(user);

        return savedTask;
    }

    @Override
    public Task updateTaskRecord(UpdateTaskRequest request) throws ChangeSetPersister.NotFoundException {

        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(ChangeSetPersister.NotFoundException::new);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDueDate(LocalDate.parse(request.getDueDate()));

        return taskRepository.save(task);
    }


    @Override
    public void deleteTaskRecord(String userId, String taskId) throws ChangeSetPersister.NotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(ChangeSetPersister.NotFoundException::new);

        Task task = taskRepository.findById(taskId)
                .orElseThrow(ChangeSetPersister.NotFoundException::new);

        user.getListOfTask().remove(task);
        userRepository.save(user);

        taskRepository.delete(task);
    }

    @Override
    public List<Task> getAllTaskRecords(String userId) throws ChangeSetPersister.NotFoundException {
        User user = userRepository.findById(userId)
                .orElseThrow(ChangeSetPersister.NotFoundException::new);

        return user.getListOfTask();
    }

    @Override
    public Task updateTaskStatus(String id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));

        task.setStatus(status);
        return taskRepository.save(task);
    }


    public static String generateUniqueNumber() {
        String number;
        do {
            number = String.valueOf(random.nextInt(90000) + 10000);
        } while (generatedNumbers.contains(number));

        generatedNumbers.add(number);
        return number;
    }


    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void updateOverdueTasks() {
        List<Task> tasks = taskRepository.findAll();
        LocalDate today = LocalDate.now();

        for (Task task : tasks) {
            if (task.getDueDate().isBefore(today) && task.getStatus() != TaskStatus.COMPLETED) {
                task.setStatus(TaskStatus.OVERDUE);
                taskRepository.save(task);
            }
        }
        System.out.println("Task due date check performed at: " + today);
    }
}
