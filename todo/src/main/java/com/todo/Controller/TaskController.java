package com.todo.Controller;

import com.todo.Repository.TaskRepository;
import com.todo.Task.TaskItems;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path= "/tasks")
public class TaskController {

    @Autowired
    public TaskRepository taskRepository;

    @PostMapping("/add")
    public TaskItems addTask(@Valid @RequestBody TaskItems taskItems){
        return taskRepository.save(taskItems);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteTask(@PathVariable Long id) {
        Optional<TaskItems> taskOptional = taskRepository.findById(id);
        if(taskOptional != null && taskOptional.isPresent()) {
            taskRepository.deleteById(id);
            return new  ResponseEntity<>("Task is deleted", HttpStatus.OK);
        }
        return new  ResponseEntity<>("Task is not exist", HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public List<TaskItems> getTask()
    {
        return taskRepository.findAll();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity update(@PathVariable Long id) {
        Optional<TaskItems> taskOptional = taskRepository.findById(id);

        if (taskOptional.isPresent()) {
            TaskItems task = taskOptional.get();
            
            // Handle null Boolean safely
            Boolean isDoneValue = task.isDone();
            boolean currentDoneStatus = (isDoneValue != null) ? isDoneValue : false;
            
            task.setDone(!currentDoneStatus);
            taskRepository.save(task);
            return new  ResponseEntity<>("Task is Updated", HttpStatus.OK);
        }
        return new  ResponseEntity<>("Task is not exist", HttpStatus.BAD_REQUEST);
    }
}