import java.util.ArrayList;

public class Driver extends User {
    private Vehicle vehicle;
    IRideManager   rideManager;



    public Driver(String name, String PhoneNumber,Vehicle V,IRideManager rideManager) {
        super(name, PhoneNumber);
        this.vehicle = V;
        this.rideManager = rideManager;

    }

    @Override
    public void DisplayProfile() {
       ArrayList<Ride> PreviousRides= rideManager.showDriverHistory(this);
       if(PreviousRides.isEmpty()){
           System.out.println("Ride History is Empty");
           return;
       }
        System.out.println(this.name+"'s Ride History: ");
       for(Ride Ride : PreviousRides){
           System.out.println(Ride.GetRider().name+" Gave "+ Ride.getRating()+" Rating.");

       }

    }


    public double AcceptRide(Ride Ride,float FuelPrice) {
        Ride.SetVehicle(this.vehicle);
        Ride.SetDriver(this);

        double RidePrice= rideManager.CalculatePrice(FuelPrice,Ride.CurrentLocation,Ride.Destination,Ride.Premium);
        Ride.SetPrice(RidePrice);

        rideManager.AddARide(Ride);
        System.out.println(this.name+" has accepted the ride for "+RidePrice+" Rs");
        return RidePrice;
    }



    public void AcceptPayment(Payments Payment){
    rideManager.AddPayments(Payment);

    }





}
