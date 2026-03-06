package com.training.dao;

import com.training.entity.Book;
import com.training.util.JPAUtil;
import javax.persistence.EntityManager;
import java.util.List;

public class BookDao {

    public void addBook(Book book) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        em.persist(book);

        em.getTransaction().commit();
        em.close();
    }

    public List<Book> getAllBooks() {

        EntityManager em = JPAUtil.getEntityManager();
        List<Book> list =
        em.createQuery("from Book", Book.class).getResultList();
        em.close();

        return list;
    }

    public Book getBook(int id) {

        EntityManager em = JPAUtil.getEntityManager();
        Book book = em.find(Book.class, id);
        em.close();

        return book;
    }

    public void updateBook(Book book) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        em.merge(book);

        em.getTransaction().commit();
        em.close();
    }

    public void deleteBook(int id) {

        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();

        Book book = em.find(Book.class, id);
        em.remove(book);

        em.getTransaction().commit();
        em.close();
    }
}