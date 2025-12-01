import java.util.ArrayList;

public class RideManager implements IRideManager {
    private ArrayList<Ride> AllRidesHistory;
    private ArrayList<Payments> AllPaymentsHistory;

    public RideManager(){
        AllRidesHistory = new ArrayList<>();
        AllPaymentsHistory = new ArrayList<>();
    }
    @Override
    public void AddARide(Ride Ride) {
        AllRidesHistory.add(Ride);
    }


    public void AddPayments(Payments Payments){
        AllPaymentsHistory.add(Payments);
    }



    public double CalculatePrice(float FuelPrice,Location CurrentLocation,Location Destination,boolean Premium){// fuel Price per Kilo Meter
        String CurrentPos=CurrentLocation.Position;
        String DesiredPos=Destination.Position;

        float CurrentLocationDistance=CurrentLocation.DistanceInKM;
        float DestinationDistance=Destination.DistanceInKM;
        if(CurrentPos==DesiredPos){
            // when locations are in same direction
            float TotalDistance= Math.abs(CurrentLocationDistance-DestinationDistance);


            if(Premium){
                return (double)  ((FuelPrice*TotalDistance)+450);
            }
            return (double) (FuelPrice*TotalDistance);
        }
        else if((DesiredPos=="East"&&CurrentPos=="West")||(DesiredPos=="West"&&CurrentPos=="East")||(DesiredPos=="North"&&CurrentPos=="South")||(DesiredPos=="South"&&CurrentPos=="North")){
            // when location are 180 apart
            if(Premium){
                return (double)  ((FuelPrice*(CurrentLocationDistance+DestinationDistance))+450);
            }
            return (double)  (FuelPrice*(CurrentLocationDistance+DestinationDistance));
        }
        else{
            // if location is random
            if(Premium){
                return (double)  (((FuelPrice*(CurrentLocationDistance+DestinationDistance))*3.14)+450);
            }
            return (double)  ((FuelPrice*(CurrentLocationDistance+DestinationDistance))*3.14);

        }
    }




    @Override
    public ArrayList<Ride> showDriverHistory(Driver driver) {
        ArrayList<Ride> DriverRides = new ArrayList<>();
        for (Ride ride : AllRidesHistory) {
            if(ride.getDriver()==driver) {
                DriverRides.add(ride);

            }
        }


        if(DriverRides.isEmpty()) {
            System.out.println(driver.name+"Has done zero rides");
        }

        return DriverRides;
    }



    @Override
    public ArrayList<Ride> showRiderHistory(Rider rider) {
        ArrayList<Ride> RiderAllRides = new ArrayList<>();
        for (Ride ride : AllRidesHistory) {
            if(ride.GetRider()==rider) {
                RiderAllRides.add(ride);

            }
        }


        if(RiderAllRides.isEmpty()) {
            System.out.println(rider.name+"Has zero previous rides");
        }

        return RiderAllRides;


    }



}
