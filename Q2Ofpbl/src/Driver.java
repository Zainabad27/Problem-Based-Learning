import java.util.ArrayList;

public class Driver extends User {
    private Vehicle vehicle;

    public Driver(String username, String password) {
        super(username, password);
    }
    public Driver(String name, String PhoneNumber,Vehicle V) {
        super(name, PhoneNumber);
        this.vehicle = V;

    }

    @Override
    public void DisplayProfile() {

    }





}
