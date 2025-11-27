import java.util.ArrayList;

public abstract class User {

    protected String UserName;
    protected String UserID;
    protected String UserRole;

    protected ArrayList<String> BorrowedHistory;



    public User(String Name,String Role){
    this.UserName=Name;
    this.UserRole=Role;
    this.BorrowedHistory=new ArrayList<>();
    }


    public void SetUserId(String id){
      this.UserID=id;



    }
    public abstract Books AddbooksInInventory(Books book);
    public abstract Books RemovebooksFromInventory(String BookName);
    public abstract Books BowrrowBooks(Books Book);
    public abstract Books RetrunBowrrowedBooks(Books Book);

    public void ShowBorrowedHistory(){
        for(String history:BorrowedHistory){
            System.out.println(history);

        }



    }


}

