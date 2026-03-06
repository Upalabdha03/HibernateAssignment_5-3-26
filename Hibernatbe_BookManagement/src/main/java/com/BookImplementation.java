package com;
import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class BookImplementation implements BookOperations {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("Hibernatbe_BookManagement");

	EntityManager em = emf.createEntityManager();

	EntityTransaction et = em.getTransaction();

	@Override
	public void addBook(Book book) {
		// TODO Auto-generated method stub

		et.begin();

		em.persist(book);

		et.commit();

		System.out.println("Book Added Successfully");
	}

	@Override
	public void viewAllBooks() {
		// TODO Auto-generated method stub

		Query q = em.createQuery("SELECT b FROM Book b");

		List<Book> list = q.getResultList();

		for (Book b : list) {

			System.out.println(
					"BookId: " +  b.getBookId() +
					" Title: " + b.getTitle() +
					" Author: " + b.getAuthor() +
					" Price: " + b.getPrice());
		}
	}

	@Override
	public void updateBookPrice(int id ,String author , double price) {
		

		et.begin();

		Query q1 = em.createQuery(
				"UPDATE Book b SET b.price=?1 WHERE b.bookId=?2 AND b.author=?3");

		q1.setParameter(1, price);
		q1.setParameter(2, id);
		q1.setParameter(3, author);

		int result = q1.executeUpdate();

		et.commit();

		if (result > 0)
			System.out.println("Book Price Updated");
		else
			System.out.println("Book Not Found");
	}

	@Override
	public void deleteBook(int id) {
		// TODO Auto-generated method stub

		et.begin();

		Book book = em.find(Book.class ,id);

		if (book != null) {

			em.remove(book);
			System.out.println("Book Deleted");

		} else {

			System.out.println("Book Not Found");
		}

		et.commit();
	}

	@Override
	public void displayBookByTitle(String title) {
		// TODO Auto-generated method stub

		Query q = em.createQuery(
				"SELECT b FROM Book b WHERE b.title=?1");

		q.setParameter(1,title);

		List<Book> list = q.getResultList();

		for (Book book : list) {

			System.out.println(
					"BookId: " + book.getBookId() +
					" Title: " + book.getTitle() +
					" Author: " + book.getAuthor() +
					" Price: " + book.getPrice());
		}
	}
}