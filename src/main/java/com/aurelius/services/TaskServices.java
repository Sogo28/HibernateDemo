package com.aurelius.services;

import com.aurelius.model.DAO.TaskDAO;
import com.aurelius.model.domain.Task;

public class TaskServices {

    private final TaskDAO taskDAO = new TaskDAO();

    public void createTask(Task task) {
        taskDAO.createTask(task);
    }

    public Task getTaskById(int id) {
        return taskDAO.getTask(id);
    }

    public void updateTask(Task task) {
        taskDAO.updateTask(task);
    }

    public void deleteTask(Task task) {
        taskDAO.deleteTask(task);
    }
}
