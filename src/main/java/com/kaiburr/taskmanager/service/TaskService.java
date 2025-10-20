package com.kaiburr.taskmanager.service;

import com.kaiburr.taskmanager.exception.ResourceNotFoundException;
import com.kaiburr.taskmanager.exception.UnsafeCommandException;
import com.kaiburr.taskmanager.model.Task;
import com.kaiburr.taskmanager.model.TaskExecution;
import com.kaiburr.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.List;
import java.util.Set;


@Service  
@RequiredArgsConstructor 
@Slf4j  
public class TaskService {
    
    private final TaskRepository taskRepository;
    
    private static final Set<String> SAFE_COMMANDS = Set.of(
        "echo", "date", "pwd", "whoami", "ls", "cat", "hostname", "uptime"
    );
    
    
    public List<Task> getAllTasks() {
        log.info("Fetching all tasks");
        return taskRepository.findAll();
    }
    
    
    public Task getTaskById(String id) {
        log.info("Fetching task with id: {}", id);
        return taskRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Task not found with id: " + id
            ));
    }
   
    public Task createTask(Task task) {
        log.info("Creating new task: {}", task.getName());
        
        validateCommand(task.getCommand());
        
        if (task.getTaskExecutions() == null) {
            task.setTaskExecutions(List.of());
        }
        
        return taskRepository.save(task);
    }
  
    public Task updateTask(String id, Task taskDetails) {
        log.info("Updating task with id: {}", id);
        
        Task existingTask = getTaskById(id);
        
        validateCommand(taskDetails.getCommand());
        
        existingTask.setName(taskDetails.getName());
        existingTask.setOwner(taskDetails.getOwner());
        existingTask.setCommand(taskDetails.getCommand());
        
        return taskRepository.save(existingTask);
    }
    
    public void deleteTask(String id) {
        log.info("Deleting task with id: {}", id);
        
        Task task = getTaskById(id);
        
        taskRepository.delete(task);
    }
    
    
    public List<Task> searchTasksByName(String name) {
        log.info("Searching tasks with name containing: {}", name);
        
        List<Task> tasks = taskRepository.findByNameContainingIgnoreCase(name);
        
        if (tasks.isEmpty()) {
            throw new ResourceNotFoundException(
                "No tasks found with name containing: " + name
            );
        }
        
        return tasks;
    }
    
    
    public Task executeTask(String id) {
    log.info("Executing task with id: {}", id);

    Task task = getTaskById(id);

    validateCommand(task.getCommand());

    TaskExecution execution = new TaskExecution(new Date());

    try {
        log.info("Running command: {}", task.getCommand());

        String os = System.getProperty("os.name").toLowerCase();
        ProcessBuilder processBuilder;

        if (os.contains("win")) {
            processBuilder = new ProcessBuilder("cmd", "/c", task.getCommand());
        } else {
            processBuilder = new ProcessBuilder("/bin/sh", "-c", task.getCommand());
        }

        processBuilder.redirectErrorStream(true);

        Process process = processBuilder.start();

        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        }

        int exitCode = process.waitFor();

        execution.setEndTime(new Date());
        execution.setOutput(output.length() > 0
                ? output.toString().trim()
                : "Command completed successfully (no output)");

        log.info("Command completed with exit code: {}", exitCode);

    } catch (Exception e) {
        log.error("Error executing command", e);
        execution.setEndTime(new Date());
        execution.setOutput("ERROR: " + e.getMessage());
    }

    task.addExecution(execution);
    return taskRepository.save(task);
}

    
  
    private void validateCommand(String command) {
        if (command == null || command.isBlank()) {
            throw new UnsafeCommandException("Command cannot be empty");
        }
        
        String firstWord = command.trim().split("\\s+")[0];
        
        if (!SAFE_COMMANDS.contains(firstWord)) {
            throw new UnsafeCommandException(
                "Command '" + firstWord + "' is not allowed. " +
                "Allowed commands: " + SAFE_COMMANDS
            );
        }
        
        String[] dangerousPatterns = {";", "&", "|", "<", ">", "$", "`", "\\"};
        for (String pattern : dangerousPatterns) {
            if (command.contains(pattern)) {
                throw new UnsafeCommandException(
                    "Command contains unsafe character: " + pattern
                );
            }
        }
        
        log.info("Command validation passed: {}", command);
    }
}