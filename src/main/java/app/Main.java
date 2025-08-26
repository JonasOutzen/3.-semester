package app;

import app.config.HibernateConfig;
import app.utils.DAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import app.entities.Point;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DAO dao = new DAO();
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
        EntityManager em = emf.createEntityManager();

        dao.beginTransaction();
        dao.createQuery1();
        dao.createQuery2();
        dao.retrieveObjects();
        dao.closeConnection();


    }
}
