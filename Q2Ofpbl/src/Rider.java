import java.util.ArrayList;

public class Rider extends User {
    IRideManager rideManager;
    public Rider(String username, String PhoneNum,IRideManager rideManager) {
        super(username, PhoneNum);
        this.rideManager = rideManager;
    }

    @Override
    public void DisplayProfile() {
        ArrayList<Ride> PreviousAllRides =rideManager.showRiderHistory(this);

        if(PreviousAllRides.isEmpty()){
            System.out.println("Ride History is Empty");
            return;
        }
        System.out.println(this.name+"'s Ride History: ");
        for(Ride Ride : PreviousAllRides){
            System.out.println(Ride.CurrentLocation.getName()+" To "+ Ride.Destination.getName() +" ,for Price: "+ Ride.getPrice());

        }

    }




    public Ride BookARide(Location CurrentLocation,Location Destination,boolean IsPremium){
        Ride NewRide= new  Ride(CurrentLocation,Destination,IsPremium);
        NewRide.SetRider(this);

        System.out.println(this.name+" Has Booked A Ride From "+CurrentLocation.getName()+" to "+Destination.getName());
        return NewRide;

    }


    public void GiveRating(Ride Ride){
        int RandomNumber=(int)(Math.random()*100);
        Ride.GiveRating(RandomNumber);

    }


    public Payments PayPrice(double Price){
        System.out.println(this.name+" has paid the fare for the ride."+Price+"Rs");

       return new Payments(this, Price);

    }

}
