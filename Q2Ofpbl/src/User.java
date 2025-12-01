import java.util.ArrayList;

public abstract class User {
    public String name;
    public String PhoneNumber;

    private ArrayList<Ride> RideHistory;


    public User(String name, String PhoneNumber) {
        this.name = name;
        this.PhoneNumber = PhoneNumber;
        RideHistory = new ArrayList<>();
    }

    public abstract void  DisplayProfile(); // Drivers Display Profile will show Details Like number Of rides rating given by previous riders and their remarks while riders display profile will show from where to where did they travel for which price.


}
