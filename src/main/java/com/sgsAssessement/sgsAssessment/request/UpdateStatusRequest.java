package com.sgsAssessement.sgsAssessment.request;

import com.sgsAssessement.sgsAssessment.enums.TaskStatus;
import lombok.Data;

@Data
public class UpdateStatusRequest {

    private String id;
    private TaskStatus status;
}
