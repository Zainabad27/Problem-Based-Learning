import java.util.Random;

public class Faculty extends User{
    ILibrarian Librarian;

    public Faculty(String name,ILibrarian Librarian){
        super(name,"Faculty");
        super.SetUserId(GenerateUserId());
        this.Librarian=Librarian;


    }
    @Override
    public Books AddbooksInInventory(Books book) {
        return null;
    }

    @Override
    public Books RemovebooksFromInventory(String BookName) {
        return null;
    }

    @Override
    public Books BowrrowBooks(Books Book) {
        Books bookInLibrary=Librarian.RemovebooksFromInventory(Book.BookName);
        if(bookInLibrary==null){
            System.out.println("This Book Is Currently not available in the Library");
            return null;
        }
        String History=this.UserName +" Borrowed "+Book.BookName+", User ID: "+this.UserID;
        this.BorrowedHistory.add(History);

        return Book;
    }

    @Override
    public Books RetrunBowrrowedBooks(Books Book) {
        Librarian.AddbooksInInventory(Book);
        String History=this.UserName +" Returned "+Book.BookName+", User ID: "+this.UserID;
        this.BorrowedHistory.add(History);
        System.out.println("Book Added Successfully to the Inventory, Returned By: "+ this.UserName +" Book Name: "+Book.BookName);

        return Book;
    }


    private static String GenerateUserId() {

        Random random=new Random();
        int number=random.nextInt(50);
        return "Fac"+(number);


    }
}
