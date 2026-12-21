package com.task.app.Service;

import com.task.app.Repo.TaskRepo;
import com.task.app.model.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    public final TaskRepo taskrepo;

    public TaskService(TaskRepo taskrepo) {
        this.taskrepo = taskrepo;
    }

    public List<Task> findAll() {
        return taskrepo.findAll();
    }

    public Task addTask(Task task) {
        return taskrepo.save(task);
    }

    public Task update(Task task) {
        return taskrepo.save(task);
    }

   public void deleteTask(Long id){
        taskrepo.deleteById(id);
   }

    public boolean markComplete(Long id) {
        Task task = taskrepo.findById(id).orElseThrow();
        if (task.isCompleted()) {
            return false;
        }
        task.setCompleted(true);
        taskrepo.save(task);
        return true;
    }
}
