import java.util.ArrayList;

public interface IRideManager {
//    void BookARide();
    public ArrayList<Ride> showDriverHistory(Driver driver);

    public ArrayList<Ride> showRiderHistory(Rider rider);

    public void AddARide(Ride Ride);

    public void AddPayments(Payments Payments);

    public double CalculatePrice(float FuelPrice,Location CurrentLocation,Location Destination,boolean Premium);
}
