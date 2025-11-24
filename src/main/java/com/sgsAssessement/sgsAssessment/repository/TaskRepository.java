package com.sgsAssessement.sgsAssessment.repository;

import com.sgsAssessement.sgsAssessment.model.Task;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, String> {
}
