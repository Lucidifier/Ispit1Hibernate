package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sf = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try{
            return (new Configuration()).configure("hibernate.cfg.xml").buildSessionFactory();
        }catch(Throwable ex) {
            System.err.println("Ne moze napraviti session factory" + String.valueOf(ex));
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSf() {
        return sf;
    }

    public static void shutdown() {
        getSf().close();
    }
}
