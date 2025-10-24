package com.aurelius.util;

import com.aurelius.model.domain.Task;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        Configuration cfg = new Configuration()
                .configure("hibernate.cfg.xml")
                .setProperty("hibernate.connection.url", System.getenv("DB_URL"))
                .setProperty("hibernate.connection.username", System.getenv("DB_USER"))
                .setProperty("hibernate.connection.password", System.getenv("DB_USER_PASS"))
                .addAnnotatedClass(Task.class);
        sessionFactory = cfg.buildSessionFactory();
    }


    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
