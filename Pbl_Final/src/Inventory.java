import java.util.ArrayList;

public class Inventory implements I_Inventory{
    public ArrayList<Books> LibraryBooks;



    public Inventory(){

    LibraryBooks=new ArrayList<>();

    }

    public void ShowAllBooks(){
        for(Books book:LibraryBooks){
            System.out.println("BookId: "+book.BookId+"\n"+"Book Name: "+book.BookName);

        }
    };

    @Override
    public int GetTotalBooks(){
    return LibraryBooks.size();
    }

    @Override
    public void AddBook(Books NewBook){


        LibraryBooks.add(NewBook);
    }

      @Override
    public Boolean SubtractBook(int Bookid){
//        boolean BookRemoved=false;
        for(Books book : LibraryBooks){

            if(book.BookId==Bookid){
                LibraryBooks.remove(book);
                return true;
//                BookRemoved=true;
            }

        }


       return false;

    }

    @Override
    public Books SearchBookByName(String bookname) {

        for(Books book:LibraryBooks){

        if(book.BookName.equals(bookname)){

            return book;


        }


        }


        return null;



//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }




}

