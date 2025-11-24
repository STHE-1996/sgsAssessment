package com.sgsAssessement.sgsAssessment.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.sgsAssessement.sgsAssessment.enums.TaskStatus;
import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    private String id;

    private String title;

    private String taskId;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    private LocalDate dueDate;

    private LocalDate createdDate;

    // Link to User
//    @ManyToOne
//    @JoinColumn(name = "assigned_user_id", referencedColumnName = "id")
//    private User user;


    @ManyToOne
    @JoinColumn(name = "assigned_user_id", referencedColumnName = "id")
    @JsonBackReference
    private User user;


}
