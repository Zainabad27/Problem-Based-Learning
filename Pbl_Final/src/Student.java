import java.util.Random;

public class Student extends User {
    ILibrarian Librarian;
    public Student(String Name,ILibrarian Librarian) {
        super(Name, "Student");
        super.SetUserId(GenerateUserId());
        this.Librarian = Librarian;
    }



    @Override
    public Books AddbooksInInventory(Books book) {
        return null;
    }

    @Override
    public Books RemovebooksFromInventory(String BookName) {
//        throw new UnsupportedOperationException("Not supported yet.");
        return null;
    }



    @Override
    public Books BowrrowBooks(Books Book) {
        Books bookInLibrary=Librarian.RemovebooksFromInventory(Book.BookName);
        if(bookInLibrary==null){
            System.out.println("This Book"+ Book.BookName +" Is Currently not available in the Library");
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
        return "Stu"+(number);


    }







}

