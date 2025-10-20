package com.kaiburr.taskmanager.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tasks")
public class Task {
    
    @Id 
    private String id;
    
    @NotBlank(message = "Task name cannot be empty")
    private String name;
    
    @NotBlank(message = "Owner cannot be empty")
    private String owner;
    
    @NotBlank(message = "Command cannot be empty")
    @Pattern(
        regexp = "^[^;&|<>$`\\\\]+$",
        message = "Command contains unsafe characters (;&|<>$`\\)"
    )
    private String command;
    
    private List<TaskExecution> taskExecutions = new ArrayList<>();
    
    
    public void addExecution(TaskExecution execution) {
        if (this.taskExecutions == null) {
            this.taskExecutions = new ArrayList<>();
        }
        this.taskExecutions.add(execution);
    }
}