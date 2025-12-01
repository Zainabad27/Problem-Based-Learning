public class Rider extends User {

    public Rider(String username, String PhoneNum) {
        super(username, PhoneNum);
    }

    @Override
    public void DisplayProfile() {

    }



    public Ride BookARide(Location CurrentLocation,Location Destination,Boolean IsPremium){
       return new Ride(CurrentLocation,Destination,IsPremium);
    }

}
