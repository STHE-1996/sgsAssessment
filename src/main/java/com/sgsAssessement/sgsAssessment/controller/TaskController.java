package com.sgsAssessement.sgsAssessment.controller;

import com.sgsAssessement.sgsAssessment.model.Task;
import com.sgsAssessement.sgsAssessment.request.TaskRequest;
import com.sgsAssessement.sgsAssessment.request.UpdateStatusRequest;
import com.sgsAssessement.sgsAssessment.request.UpdateTaskRequest;
import com.sgsAssessement.sgsAssessment.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;
    @PostMapping("/CreateTask")
    private Task CreateTask(@RequestBody TaskRequest request) throws ChangeSetPersister.NotFoundException {
        return taskService.createTaskRecord(request);
    }

    @PostMapping("/UpdateTask")
    private Task UpdateTask(@RequestBody UpdateTaskRequest request) throws ChangeSetPersister.NotFoundException {
        return taskService.updateTaskRecord(request);
    }


    @DeleteMapping("/deleteTask/{userId}/{taskId}")
    public ResponseEntity<String> deleteTaskRecord(@PathVariable String userId, @PathVariable String taskId) {
        try {
            taskService.deleteTaskRecord(userId, taskId);
            return ResponseEntity.ok("Task record deleted successfully.");
        } catch (ChangeSetPersister.NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }


    @GetMapping("/GetAllTask/{userId}")
    public ResponseEntity<?> getAllTaskRecords(@PathVariable String userId) {
        try {
            List<Task> taskRecords = taskService.getAllTaskRecords(userId);
            return ResponseEntity.ok(taskRecords);
        } catch (ChangeSetPersister.NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

//    @PutMapping("/updateStatus")
//    public Task updateTaskStatus(@RequestBody UpdateStatusRequest request) {
//        return taskService.updateTaskStatus(request.getId(), request.getStatus());
//    }



}
