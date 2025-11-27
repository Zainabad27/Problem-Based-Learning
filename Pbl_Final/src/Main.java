//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

        I_Inventory BahriaLibraryInventory=new Inventory();
        // at this moment we are implementing Abstraction and runtime polymorphism by injecting the I_Inventory through the constructor
        // if we want to scale our App in future we just have to make a class implements this I_Inventory interface and inject it here in the library
        // constructor to scale our app or in if we want to test our class we just have to make a mock class implements I_Inventory interface and inject into the
        // librarian class.
        ILibrarian Librarian1=new Librarian("Zain",BahriaLibraryInventory);
        Books book1=new Books("Ego is the enemy","Ryan Holiday");
        Books book2=new Books("Obstacle is the way","Ryan Holiday");
        Books book3=new Books("Meezan","Javed Ahmed");
        Books book4=new Books("Think and Grow Rich","Napolean Hill");
        Books book5=new Books("God Arises","Waheedudin Khan");
        Books book6=new Books("The God Delusion","Richard Dawkins");



        Librarian1.AddbooksInInventory(book1);
        Librarian1.AddbooksInInventory(book2);
        Librarian1.AddbooksInInventory(book3);
        Librarian1.AddbooksInInventory(book4);
        Librarian1.AddbooksInInventory(book5);
        Librarian1.AddbooksInInventory(book6);


        Faculty F1=new Faculty("Dr Abdullah Ayub",Librarian1);
        Student S1=new Student("Ali Hassan",Librarian1);



        S1.BowrrowBooks(book1);
//       S1.RetrunBowrrowedBooks(book1);

        F1.BowrrowBooks(book1);


        S1.ShowBorrowedHistory();


        Librarian1.ShowAllBooksInLibrary();



}
