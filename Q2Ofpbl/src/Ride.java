public class Ride {
    public Location CurrentLocation;
    public Location Destination;
    public Boolean Premium ; // Premium means AC
    public String Remarks;
    protected Vehicle vehicle;
    private int Rating;


    private Double Price;



    private Driver driver;
    private Rider customer;





    public Ride(Location CurrentLocation, Location Destination,boolean  IsPremium) {
        this.CurrentLocation = CurrentLocation;
        this.Destination = Destination;
        this.Premium = IsPremium;
    }


   public void GiveRating(int Rating){
        this.Rating = Rating;

   }

   public void GiveRemarks(String Remarks){
        this.Remarks = Remarks;
   }

   public int getRating(){
        return this.Rating;
   }


   public void SetVehicle(Vehicle V){
        this.vehicle = V;
   }


   public void SetPrice(Double Price){

        this.Price = Price;
   }


   public Double getPrice(){
        return this.Price;
   }




   public void AcceptRide(Rider customer){
        this.customer = customer;
   }


   public double CalculatePrice(float FuelPrice){// fuel Price per Kilo Meter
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


}
