package com;

import java.util.Scanner;

public class BookMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		BookImplementation impl = new BookImplementation();

		while (true) {

			System.out.println("----------===== BOOK MANAGEMENT SYSTEM =====------------");
			System.out.println("1 Add New Book");
			System.out.println("2 View All Books");
			System.out.println("3 Update Book Price");
			System.out.println("4 Delete Book");
			System.out.println("5 Display Book by Title");
			System.out.println("6 Exit");

			System.out.println("Enter your choice");

			int choice = sc.nextInt();
			
			switch (choice) {

			case 1:

				Book b = new Book();

				System.out.println("Enter Book Title");
				b.setTitle(sc.next());

				System.out.println("Enter Author Name");
				b.setAuthor(sc.next());

				System.out.println("Enter Price");
				b.setPrice(sc.nextDouble());

				impl.addBook(b);

				break;

			
			case 2:

				impl.viewAllBooks();

				break;

			
			case 3:
				System.out.println("Enter BookId");
				int id = sc.nextInt();

				System.out.println("Enter Author");
				String author = sc.next();

				System.out.println("Enter NewPrice");
				double price = sc.nextDouble();

				impl.updateBookPrice(id, author, price);

				break;

		
			case 4:
				System.out.println("Enter BookId for  delete");
				int deleteId = sc.nextInt();

				impl.deleteBook(deleteId);

				break;

			case 5:

				System.out.println("Enter Book Title");
				String title = sc.next();

				impl.displayBookByTitle(title);

				break;

			
			case 6:

				System.out.println("Thank You");
				System.exit(0);

			default:
				System.out.println("Invalid Choice");

			}
		}
	}
}