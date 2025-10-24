package com.aurelius.model.DAO;

import com.aurelius.model.domain.Task;
import com.aurelius.util.HibernateUtil;
import com.aurelius.util.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class TaskDAO {

    private final String TAG = "TaskDAO";

    public void createTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();
        session.persist(task);
        tx.commit();

        session.close();
        Logger.print(TAG, "Task created successfully");
    }

    public Task getTask(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Task task = session
                .createSelectionQuery("from Task where id = :id", Task.class)
                .setParameter("id", id)
                .getSingleResultOrNull();

        session.close();
        return task;
    }

    public void updateTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();
        session.merge(task);
        tx.commit();

        session.close();
        Logger.print(TAG, "Task updated successfully");
    }

    public void deleteTask(Task task) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();
        session.remove(task);
        tx.commit();

        session.close();
        Logger.print(TAG, "Task deleted successfully");
    }

}
