package com;

public interface BookOperations {

	void addBook(Book b);

	void viewAllBooks();

	void updateBookPrice(int id, String author, double price);

	void deleteBook(int id);

	void displayBookByTitle(String title);
}