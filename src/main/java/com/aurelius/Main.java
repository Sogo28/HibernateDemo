package com.aurelius;

import com.aurelius.model.domain.Task;
import com.aurelius.services.TaskServices;
import com.aurelius.util.HibernateUtil;
import com.aurelius.util.Logger;

public class Main {
    private static final String TAG = "Main";

    public static void main(String[] args) {
        TaskServices taskServices = new TaskServices();

//
//        // Create a task
//        Task t = new Task("Refactoring again and again");
//        taskServices.createTask(t);
//
//        // Update a created Task
//        // Get the task :
//        t = taskServices.getTaskById(7);
//        Logger.print(TAG, "Updating " + t.toString());
//        // Set the new values
//        t.setDescription("This is an updated description");
//        // Update
//        taskServices.updateTask(t);

        // Delete a Task
        Task t = taskServices.getTaskById(6);
        Logger.print(TAG, "Deleting " + t.toString());
        taskServices.deleteTask(t);
        HibernateUtil.shutdown();
        System.out.println("Done !");
    }
}