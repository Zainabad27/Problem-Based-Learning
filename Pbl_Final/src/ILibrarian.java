public interface ILibrarian {

    public Books AddbooksInInventory(Books book);

    public Books RemovebooksFromInventory(String BookName);

    public void ShowAllBooksInLibrary();
}
