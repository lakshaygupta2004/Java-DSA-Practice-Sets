import java.util.ArrayList;

class Book{
    public String name, author;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }
    public String toString(){
        return "Book{" + "name'" + name + "', author = '" + author + '\'' + '}';
    }
}
class Library{
    public ArrayList<Book> books;
    public Library(ArrayList<Book> books) {
        this.books = books;
    }
    public void addBook(Book book){
        System.out.println("This Book has been added to the Library");
        this.books.add(book);
    }
    public void issueBook(Book book, String issued_to, String issue_on){
        System.out.println("This Book has been Issued from the Library to : " + issued_to + " on : " + issue_on);
        this.books.remove(book);
    }
    public void returnBook(Book book){
        System.out.println("The Book has been returned " + book);
        this.books.add(book);
    }
}
                                                 // Library Management System
public class Main {
    public static void main(String[] args) {

        ArrayList<Book> b = new ArrayList<>();
        Book b1 = new Book("Book1", "Author1");
        b.add(b1);
        Book b2 = new Book("Book2", "Author2");
        b.add(b2);
        Book b3 = new Book("Book3", "Author3");
        b.add(b3);
        Book b4 = new Book("Book4", "Author4");
        b.add(b4);
        Library l = new Library(b);
        l.addBook(new Book("book5", "author5"));
        System.out.println(l.books);
        l.issueBook(b3," Lakshay "," 13");
        System.out.println(l.books);
        l.returnBook(b3);
        System.out.println(l.books);
    }
}