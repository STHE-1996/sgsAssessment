package com.sgsAssessement.sgsAssessment.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    private String responseMessage;
    private String developerMessage;
    private String responseCode;
    private Object data;

    public String getResponseMessage() {
        return responseMessage;
    }

    public GenericResponse setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
        return this;
    }

    public String getDeveloperMessage() {
        return developerMessage;
    }

    public GenericResponse setDeveloperMessage(String developerMessage) {
        this.developerMessage = developerMessage;
        return this;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public GenericResponse setResponseCode(String responseCode) {
        this.responseCode = responseCode;
        return this;
    }

    public Object getData() {
        return data;
    }

    public GenericResponse setData(Object data) {
        this.data = data;
        return this;
    }
}
