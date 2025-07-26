package com.fe.dao;

import com.fe.pojo.Student;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public class StudentDAO {
    private static EntityManagerFactory emf;

    public StudentDAO(String persistenceUnitName){
        if (emf == null){
            emf = Persistence.createEntityManagerFactory(persistenceUnitName);
        }
    }
    public  void save(Student student){
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        }catch (Exception e){
            if (em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }finally {
            em.close();
        }
    }

    public List<Student> getStudents() {
        EntityManager em =  emf.createEntityManager();
        try {
            return em.createQuery("FROM Student", Student.class).getResultList();
        }finally {
            em.close();
        }
    }
    public void close() {
        if (emf != null) {
            emf.close();
        }
    }
}
