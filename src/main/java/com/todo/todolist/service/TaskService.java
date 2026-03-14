package com.todo.todolist.service;

import com.todo.todolist.model.Task;
import com.todo.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService  {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository){
        this.repository = repository;
    }

    public List<Task> getAllTasks(){
        return repository.findAll();
    }

    public Task saveTask(Task task){
        return repository.save(task);
    }

    public void deleteTask(Long id){
        repository.deleteById(id);
    }

}