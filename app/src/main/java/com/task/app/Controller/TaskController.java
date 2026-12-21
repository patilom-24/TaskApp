package com.task.app.Controller;

import com.task.app.Repo.TaskRepo;
import com.task.app.Service.TaskService;
import com.task.app.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class TaskController {
    @Autowired
    TaskService taskservice;
    @PostMapping("/add")
    public ResponseEntity<Task> addTask(@RequestBody Task task){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskservice.addTask(task));
    }
}
