public class Ride {
    public Location CurrentLocation;
    public Location Destination;
    public Boolean Premium; // Premium means AC

    protected Vehicle vehicle;
    private int Rating;


    private Double Price;


    private Driver driver;
    private Rider customer;

    public void setPrice(Double Price) {
        this.Price = Price;
    }
    public Driver getDriver() {
        return this.driver;
    }


    public Rider GetRider() {

        return this.customer;
    }

    public void SetDriver(Driver driver) {
        this.driver = driver;
    }

    public void SetRider(Rider rider) {
        this.customer = rider;
    }


    public Ride(Location CurrentLocation, Location Destination, boolean IsPremium) {
        this.CurrentLocation = CurrentLocation;
        this.Destination = Destination;
        this.Premium = IsPremium;
    }


    public void GiveRating(int Rating) {
        this.Rating = Rating;

    }


    public int getRating() {
        return this.Rating;
    }


    public void SetVehicle(Vehicle V) {
        this.vehicle = V;
    }


    public void SetPrice(Double Price) {

        this.Price = Price;
    }


    public Double getPrice() {
        return this.Price;
    }


}
