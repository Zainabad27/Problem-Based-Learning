public interface I_Inventory {
    public int GetTotalBooks();
    public void AddBook(Books NewBook);
    public Boolean SubtractBook(int Bookid);
    public Books SearchBookByName(String bookname);


    public void ShowAllBooks();

}

