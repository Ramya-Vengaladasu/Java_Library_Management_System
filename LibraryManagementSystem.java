// Book Class(Model)
class Book {
    int bookId;
    String title;
    String author;
    boolean isAvailable;
    
    // Constructor
    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
    
    // Getters
    public int getBookId() {
        return bookId;
    }
    
    public boolean getAvailable() {
        return isAvailable;
    }
    
    // Setters
    void setAvailable(boolean status) {
        this.isAvailable = status;
    }
    
    // Display Book Details
    void displayDetails() {
        System.out.println(bookId + " | " + title + " | " + author + " | Available: " + isAvailable);
    }
}

class Library {
    private Book[] books = new Book[10];
    private int count = 0;
    
    // Add Book
    public void addBook(Book book) {
        books[count] = book;
        count++;
        System.out.println("Book Added Successfully");
    }
    
    // Display All Books
    public void displayBooks() {
        for(int i=0; i<count; i++) {
            books[i].displayDetails();
        }
    }
    
    // Issue Book
    public void issueBook(int id) {
        for(int i=0; i<count; i++){
            if(books[i].getBookId() == id) {
                if(books[i].getAvailable()) {
                    books[i].displayDetails();
                    books[i].setAvailable(false);
                    System.out.println("Book Issued Successfully");
                    return;
                } else {
                    System.out.println("Already Issued");
                    return;
                }
            }
        }
        System.out.println("Book Not Found");
    }
    
    // Return Book
    public void returnBook(int id) {
        for(int i=0; i<count; i++){
            if(books[i].getBookId() == id) {
                books[i].displayDetails();
                books[i].setAvailable(true);
                System.out.println("Book Returned Successfully");
                return;
            }
        }
        System.out.println("Book Not Found");
    }
}

// Driver Class
public class LibraryManagementSystem {
    public static void main(String[] args) {
        
        Library library = new Library();
        
        // Add Books
        library.addBook(new Book(101, "Java", "James"));
        library.addBook(new Book(102, "OOP", "Robert"));
        
        // Display Books
        library.displayBooks();
        
        // Issue Books
        library.issueBook(101);
        
        // Display Books
        library.displayBooks();
        
        // Try Issuing Again
        library.issueBook(101);
        
        // Return Book
        library.returnBook(101);
        
        // Display Books
        library.displayBooks();
        
        // Invalid Book ID
        library.issueBook(999);
    }
}