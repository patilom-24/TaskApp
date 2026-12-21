    package com.task.app.Controller;

    import com.task.app.Service.TaskService;
    import com.task.app.model.Task;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    public class TaskController {
        @Autowired
        TaskService taskservice;

        @GetMapping("/tasks")
        public ResponseEntity<List<Task>> getAllTask(){
            return ResponseEntity.ok(taskservice.findAll());
        }
        @PostMapping("/add")
        public ResponseEntity<Task> addTask(@RequestBody Task task){
            return ResponseEntity.status(HttpStatus.CREATED).body(taskservice.addTask(task));
        }

        @PostMapping("/update")
        public ResponseEntity<Task> updateTask(@RequestBody Task task){
            return ResponseEntity.ok(taskservice.update(task));
        }

        @DeleteMapping("/delete/{id}")
        public ResponseEntity<Void> deleteTask(@PathVariable Long id){
            taskservice.deleteTask(id);
            return ResponseEntity.noContent().build();
        }

        @PostMapping("/complete/{id}")
        public ResponseEntity<Boolean> completeTask(@PathVariable Long id) {
            if (!taskservice.markComplete(id)) {
                return ResponseEntity.badRequest().body(false);
            }
            return ResponseEntity.ok(true);
        }
    }
