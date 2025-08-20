import java.util.Scanner;
                                             // Library
class library{
    private String[] books;
    private int count;
    private int no_of_books;
    private int monitor;

    library(){
        this.books = new String[20];
        this.count = 0;
        this.no_of_books = 0;
    }

    public void addBook(String book){
        books[no_of_books] = book;
        System.out.println(book + "Book added Successfully");
        no_of_books++;
    }
    public void availableBooks(){
        System.out.println("The available books are : ");
        for(int i=0;i<books.length;i++){
            if(books[i]==null){
                continue;
            }
            System.out.println("* " + books[i]);
        }
    }
    public void issueBook(String book){
        for(int i=0;i<no_of_books;i++){
            if(books[i]==book){
                System.out.println(book + "is issued...");
                books[i]=null;
                count=1;
                monitor=1;
                break;
            }
        }
        if(monitor==0){
            System.out.println(book + "is not available here...");
        }
    }
    public void returnBook(String book){
        if(books[count]==null) {
            System.out.println("Return book to library...");
            books[no_of_books] = book;
            System.out.println(book + "Book returned successfully...");
            no_of_books++;
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        library lib = new library();

        lib.addBook("Ramayan ");
        lib.addBook("Mahabharat ");
        lib.addBook("Bhagwad Gita ");
        lib.availableBooks();
        lib.issueBook("Mahabharat ");
        lib.availableBooks();
        lib.returnBook("Mahabharat ");
        lib.availableBooks();

    }
}