package labprograms;

class Book {
    //Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.Default Constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    //2,parameterized constructor(4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //3.Overloaded constructor(2 parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;


    }

    //4.Overloaded constructor(3 parameters)
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;

    }

    //Display method
    void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author : " + author);
        System.out.println("price :" + price);
        System.out.println("------------------------------");
    }
}


public class BookDrivers {
    static void main() {
        Book b1=new Book();
        Book b2=new Book(102,"Javaprogramming","jame Gosling",650.50);
        Book b3=new Book(103,"pythonprogramming");
        Book b4=new Book(104,"Effective Java","Joshu Bloch");
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}
