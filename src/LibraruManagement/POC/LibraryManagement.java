package LibraruManagement.POC;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("start using our app !!");
		
//		This is user input purpose .
		Scanner scanner = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();
		boolean flag = true;
		
//		To display this options multiple time .
		while (flag) {
			System.out.println("1.Create book");
			System.out.println("2.Update book");
			System.out.println("3.Delete book");
			System.out.println("4.Find by book ID");
			System.out.println("5.display All books");
			System.out.println("6.EXIT");
			System.out.println("Choose any service btw(1-6)");
			System.out.println("=================================");
			
//			Enter the Choosing values
			int choice = scanner.nextInt();// 1 -6

			switch (choice) {
			
//			this is To insert a books based on the below requirements.
			case 1: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				System.out.println("enter book name");
				scanner.nextLine();
				String name = scanner.nextLine();
				System.out.println("enter book author");
				String aothor = scanner.nextLine();
				System.out.println("enter price");
				double price = scanner.nextDouble();
				System.out.println("enter year");
				int year = scanner.nextInt();

				Book book = new Book(bookId, name, aothor, price, year);
				libraryService.createBook(book);
				break;

			}
			
			
//			Enter the book id to update that book but, without not update book id.
			case 2: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				System.out.println("enter book name");
				scanner.nextLine();
				String name = scanner.nextLine();
				System.out.println("enter book author");
				String aothor = scanner.nextLine();
				System.out.println("enter price");
				double price = scanner.nextDouble();
				System.out.println("enter year");
				int year = scanner.nextInt();

				libraryService.updateBook(bookId, name, aothor, price, year);
				break;
			}
			
//			Enter the book id to delete.
			case 3: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.deleteBook(bookId);
				break;
			}
			
			
//			Enter the book id to find the single book .
			case 4: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.FindBookById(bookId);
				break;
			}
			
//			To find the all books.
			case 5: {
				libraryService.FindAllBooks();
				break;
			}
			
//			Again visiting purpose.
			case 6: {
				System.out.println("Thanks for coming visit again !");
				flag = false;
				break;
			}
			
//			User not entered  1 - 6 other wise default statement .
			default:
				System.err.println("Your choiced Invalid. So, choose again");
				break;
			}
		}
	}

}
