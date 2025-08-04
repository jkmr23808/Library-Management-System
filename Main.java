
import java.util.*;

class Library{
 private List<Book> books = new ArrayList<>();
 public void addBook(Book book) {
 books.add(book);
 System.out.println("Book added successfully!");
 }
 public void viewBooks() {
 if (books.isEmpty()) {
 System.out.println("No books available.");
 return;
 }
 System.out.println("\n=== Book List ===");
 for (Book b : books) {
 System.out.println(b);
 }
 }
 public void borrowBook(int id) {
     for (Book b : books){
         if (b.getId() == id) {
             if (b.isAvailable()) {
             b.setAvailable(false);
             System.out.println("Book borrowed successfully.");
             } 
             else {
                 System.out.println("Book is already borrowed.");
         }
         return;
         }
     }
 System.out.println("Book ID not found.");
 }
 
 public void returnBook(int id) {
 for (Book b : books) {
 if (b.getId() == id) {
 if (!b.isAvailable()) {
 b.setAvailable(true);
 System.out.println("Book returned successfully.");
 } else {
 System.out.println("This book was not borrowed.");
 }
 return;
 }
 }
 System.out.println("Book ID not found.");
 }
 public void searchBook(String keyword) {
    boolean found = false;
    for (Book b : books) {
        if(b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println(b);
            found = true;
        }
    }
    if (!found) {
        System.out.println("No book found with that title.");
    }
 }
 public void removeBook(int id) {
    boolean removed = books.removeIf(b -> b.getId() == id);
    if (removed) {
        System.out.println("Book removed successfully.");
    } else {
        System.out.println("Book ID not found.");
    }
    }
 }
 
 class Book {
 private int id;
 private String title;
 private String author;
 private boolean isAvailable;
 public Book(int id, String title, String author) {
 this.id = id;
 this.title = title;
 this.author = author;
 this.isAvailable = true;
 }
 public int getId() {
 return id;
 }
 public String getTitle() {
 return title;
 }
 public String getAuthor() {
 return author;
 }
 public boolean isAvailable() {
 return isAvailable;
 }
 public void setAvailable(boolean available) {
 this.isAvailable = available;
 }
 @Override
 public String toString() {
 return id + ". " + title + " by " + author + " [" + (isAvailable ?
"Available" : "Borrowed") + "]";
 }
}


public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
    Library library = new Library();
    library.addBook(new Book(1, "The Alchemist", "Paulo Coelho"));
    library.addBook(new Book(2, "Wings of Fire", "A.P.J Abdul Kalam"));
    library.addBook(new Book(3, "Harry Potter", "J.K. Rowling"));
    while (true) {
    System.out.println("\n=== LIBRARY MENU ===");
    System.out.println("Press 1 to View Books");
    System.out.println("Press 2 to Add Books");
    System.out.println("Press 3 to Borrow Books");
    System.out.println("Press 4 to Return Book");
    System.out.println("Press 5 to Search Book");
    System.out.println("Press 6 to Remove Book");
    System.out.println("Press 7 to Exit");
    System.out.print("Choose option: ");
    int choice = sc.nextInt();
    sc.nextLine();
    switch (choice) {
    case 1:
    library.viewBooks();
    break;
    case 2:
    System.out.print("Enter Book ID: ");
    int id = sc.nextInt();
    sc.nextLine();
    System.out.print("Enter Title: ");
    String title = sc.nextLine();
    System.out.print("Enter Author: ");
    String author = sc.nextLine();
    library.addBook(new Book(id, title, author));
    break;
    case 3:
    System.out.print("Enter Book ID to borrow: ");
    int borrowId = sc.nextInt();
    library.borrowBook(borrowId);
    break;
    case 4:
    System.out.print("Enter Book ID to return: ");
    int returnId = sc.nextInt();
    library.returnBook(returnId);
    break;
    case 5:
    System.out.print("Enter keyword to search: ");
    String keyword = sc.nextLine();
    library.searchBook(keyword);
    break;
    case 6:
    System.out.print("Enter Book ID to remove: ");
    int removeId = sc.nextInt();
    library.removeBook(removeId);
    break;
    case 7:
    System.out.println("Thank you! Exiting Library System.");
    sc.close();
    return;
    default:
    System.out.println("There is no choice in this number");
    }
    }
    }
}