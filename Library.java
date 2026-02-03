import java.util.ArrayList;
import java.util.Scanner;

class Book{

   //atributes._ .     . _.

   private String title;
   private String author;
   private int year;
   private int collectionNum;
   
   
   //constructor to initialize
   
   public Book(String title,String author,int year,int collectionNum){
      this.title = title;
      this.author = author;
      this.year = year;
      this.collectionNum = collectionNum;
   }
   
      //Getters
      
      public String getTitle(){
         return title;
      }
      
      public String getAuthor(){
         return author;
      }
      
      public int getYear(){
         return year;
      }
      
      public int getCollectionNum(){
         return collectionNum;
      }
      
      //Setters
      
      public void setTitle(String title){
         this.title = title;
      }
      
      public void setAuthor(String author){
         this.author = author;
      }
      
       public void setyear(int year){
         this.year = year;
      }
      
       public void setcollectionNum(int collectionNum){
         this.collectionNum = collectionNum;
      }
         
      
      //methor book detail
      
      public void displayBookInfo(){
         System.out.println("Title "+title+", Author "+author+ ", year "+year+", Collection number "+collectionNum);
      }
}
   
   
class Lib{

  private ArrayList<Book> books;
  
  //constructor 
  public Lib(ArrayList<Book> books){
      this.books = books;
  }
  
  //method
  public void displayLibraryBooks(){
      for (int i = 0; i < books. size();i++){
         books.get(i).displayBookInfo();
      }
  }
  
  public void removeBook(int collectionNum){
      for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getCollectionNum() == collectionNum) {
                books.remove(i);
                System.out.println("Book with collection number " + collectionNum + " removed.");
                return;
            }
        }
        System.out.println("No book found with collection number " + collectionNum);
  
      }
      
   public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added");
    }
      
      

}

public class Library{

    static void printMenu(){
               System.out.println("1. Add new book to the list");
               System.out.println("2. Remove a book by index");
               System.out.println("3.Display all books");
               System.out.println("4.Exit");
       
   }
    public static void main(String[] args){
      Book book1 = new Book("1984", "George Orwell", 1949, 101);
      Book book2 = new Book("The Hobbit", "J.R.R. Tolkien", 1937, 103);
   
           
      ArrayList<Book> myBooks = new ArrayList<>();
      myBooks.add(book1);
      myBooks.add(book2);
      
      Lib library = new Lib(myBooks);
      
      library.displayLibraryBooks();
      
      Scanner scanner = new Scanner(System.in);
      
      printMenu();
      
      System.out.println("Enter your choice (1-4): ");
      int user = scanner.nextInt();
      
      while (user != 4){
         switch(user){
            case 1:
               System.out.print("Enter title: ");
               String title = scanner.nextLine();
               scanner.nextLine();
               System.out.print("Enter author: ");
               String author = scanner.nextLine();
               System.out.print("Enter year: ");
               int year = scanner.nextInt();
               scanner.nextLine();
               System.out.print("Enter collection number: ");
               int collectionNum = scanner.nextInt();  
               scanner.nextLine();
               Book newBook = new Book(title, author, year, collectionNum);    
               library.addBook(newBook);  
               library.displayLibraryBooks();     
               break;
            case 2:
               System.out.println("Enter a reference number to remove a book:");
               int num = scanner.nextInt();
               library.removeBook(num);
               library.displayLibraryBooks();
               break;
            case 3:
               System.out.println("Displaying all the books in the library");
               library.displayLibraryBooks();
               break;
            default:
               System.out.println("Enter a proper value");
          }
         printMenu();
         System.out.println("Enter your choice (1-4): ");
         user = scanner.nextInt(); 
     }
   System.out.println("See ya");


      
   }
}
