import java.util.Random;

public class Librarian extends User implements ILibrarian {
    I_Inventory InventoryManager;
    public Librarian(String name,I_Inventory InventoryManager){


        super(name,"Librarian");

        super.SetUserId(GenerateUserId());

        this.InventoryManager=InventoryManager;

    }


    @Override
    public Books AddbooksInInventory(Books book) {
        Books NewBook=new Books(book.BookName,book.BookAuthor);
        int TotalBooks=InventoryManager.GetTotalBooks();
        NewBook.SetBookId((TotalBooks+1));

        InventoryManager.AddBook(NewBook);


        return NewBook;
    }

    @Override
     public Books RemovebooksFromInventory(String BookName){
         Books book=InventoryManager.SearchBookByName(BookName);
         if(book==null){
             System.out.println("Book Not Found In T");
         return null;


         }


         boolean Bookdeleted=InventoryManager.SubtractBook(book.BookId);
         if(Bookdeleted){
             System.out.println(BookName+" Deleted From the Inventory");
         return book;


         }



         return book;
    }


    public Books SearchBookInInventory(String BookName){
       Books book= InventoryManager.SearchBookByName(BookName);
       if(book==null){
           System.out.println("Book Not Found");
       }

       return book;

    }



    @Override
    public Books BowrrowBooks(Books Book){
        String History=this.UserName +" Borrowed "+Book.BookName;
        this.BorrowedHistory.add(History);

        return Book;




    }

    @Override
    public Books RetrunBowrrowedBooks(Books Book) {
        return null;
    }


    public void ShowAllBooksInLibrary(){
        InventoryManager.ShowAllBooks();



    }


    private static String GenerateUserId() {

        Random random=new Random();
        int number=random.nextInt(50);
        return "Lib"+(number);


    }


}
