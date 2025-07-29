package com.fe.dao;

import com.fe.pojo.Author;
import jakarta.persistence.*;

public class AuthorDAO {
    private static EntityManagerFactory emf;
    public AuthorDAO(String persistenceUnitName){
        if (emf == null){
            emf = Persistence.createEntityManagerFactory(persistenceUnitName);
        }
    }
    public void save(Author author){
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(author);
            em.getTransaction().commit();
        }catch (Exception e){
            if (em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
        finally {
            em.close();
        }
    }
    public Author findById(Long id){
        EntityManager em = emf.createEntityManager();
        try{
            String jpql = "SELECT a FROM Author a LEFT JOIN FETCH a.books WHERE a.id = :authorId";
            TypedQuery<Author> query = em.createQuery(jpql, Author.class);
            query.setParameter("authorId", id);
            return query.getSingleResult();
        }catch (NoResultException e){
            return  null;
        }
        finally {
            em.close();
        }
    }
    public void close(){
        if(emf !=null){
            emf.close();
        }
    }
}
