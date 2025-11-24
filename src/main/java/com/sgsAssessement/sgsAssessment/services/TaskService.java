package com.sgsAssessement.sgsAssessment.services;

import com.sgsAssessement.sgsAssessment.enums.TaskStatus;
import com.sgsAssessement.sgsAssessment.model.Task;
import com.sgsAssessement.sgsAssessment.request.TaskRequest;
import com.sgsAssessement.sgsAssessment.request.UpdateTaskRequest;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.List;

public interface TaskService {
    Task createTaskRecord(TaskRequest request) throws ChangeSetPersister.NotFoundException;

    Task updateTaskRecord(UpdateTaskRequest request) throws ChangeSetPersister.NotFoundException;

    void deleteTaskRecord(String userId, String taskId) throws ChangeSetPersister.NotFoundException;

    List<Task> getAllTaskRecords(String userId) throws ChangeSetPersister.NotFoundException;

    Task updateTaskStatus(String id, TaskStatus status);
}
