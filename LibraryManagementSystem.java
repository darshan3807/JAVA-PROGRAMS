import java.util.*;
import java.util.Scanner;
import java.util.ArrayList;
class Book{
    int id;
    String title;
    String author;

    Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
    }

}

public class LibraryManagementSystem{

    public static void main(String [] args){
        //Array list declaration
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<Book>();

        int choice;
        do{
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4.Delete Book");
            System.out.println("5. Update Book");
            System.out.println("6. Exit");
            choice = sc.nextInt();
        

        switch(choice){
            case 1:
                System.out.println("Enter Book ID: ");
                int id = sc.nextInt();
                System.out.println("Enter Book Title: ");
                String title = sc.nextLine();
                System.out.println("Enter Book Author: ");
                String author = sc.nextLine();
                Book book = new Book(id, title, author);
                books.add(book);
                System.out.println("Book added successfully.");
                break;

            case 2:
                System.out.println("Books in the library: ");
                for(Book b : books){
                    System.out.println("Book ID: " +b.id + ", Book Title: " + b.title + ", Book Author: " + b.author);
                }
                break;

            case 3:
                System.out.println("Enter Book ID to search: ");
                int searchid= sc.nextInt();

                Boolean found = false;
                for(Book b:books){
                if(searchid == b.id){
                    System.out.println("Book found Successfully");
                    System.out.println("Book ID:"+b.id);
                    System.out.println("Book title :" +b.title);
                    System.out.println("Book author:"+b.author);
                    found = true;
                    break;
                }
            }

                if(!found){
                    System.out.println("Book Not Found");
                    break;
                }

                
            case 4:
                System.out.println("Enter Book ID to delete: ");
                int deleteid = sc.nextInt();
                Boolean deleted = false;
                for(Book b:books){
                    if(deleteid == b.id){
                        books.remove(b);
                        System.out.println("Book deleted successfully.");
                        deleted = true;
                        break;
                    }
                }
                if(!deleted){
                    System.out.println("Book Not Found");
                }

                break;
            
            case 5:
                System.out.println("Enter Book ID to update: ");
                int updateid = sc.nextInt();
                Boolean updated = false;
                for(Book b:books){
                    if(updateid == b.id){
                        System.out.println("Enter new Book Title: ");
                        String newTitle = sc.nextLine();
                        System.out.println("Enter new Book Author: ");
                        String newAuthor = sc.nextLine();
                        books.remove(b);
                        Book newBook = new Book(updateid, newTitle, newAuthor);
                        books.add(newBook);
                        System.out.println("Book updated successfully.");
                        updated = true;
                        break;
                    }
                }
                if(!updated){
                    System.out.println("Book Not Found");
                }
                break;
                
        }
        } while(choice != 6);
    }
}