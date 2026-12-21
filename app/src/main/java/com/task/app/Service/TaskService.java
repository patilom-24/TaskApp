package com.task.app.Service;

import com.task.app.Repo.TaskRepo;
import com.task.app.model.Task;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    public final TaskRepo taskrepo;
    public TaskService(TaskRepo taskrepo) {
        this.taskrepo=taskrepo;
    }

    public Task addTask(Task task){
        return taskrepo.save(task);
    }
}
