package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.kce.bean.Book;
import com.kce.util.HibernateUtil;

public class BookDAO {

    public Book findBook(String bookID) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Book book = null;

        try {
            book = session.get(Book.class, bookID);
        } finally {
            session.close();
        }

        return book;
    }

    public void updateAvailableCopies(String bookID, int newCopies) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Book book = session.get(Book.class, bookID);

            if (book != null) {
                book.setAvailableCopies(newCopies);
                session.update(book);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}