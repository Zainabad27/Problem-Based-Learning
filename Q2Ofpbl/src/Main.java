//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IRideManager RideManager=new RideManager();
    Vehicle Corolla=new Vehicle("MGH4419","2019");
    Rider Ali=new Rider("Ali","0336358057",RideManager);
    Driver Zain=new Driver("Zain","03137866451",Corolla,RideManager);


    Location Currrent=new Location("Gulshan Iqbal",(float)4.6,"West");
    Location Destination=new Location("Bahria University",(float)2.9,"East");


    Ride BookedRide=Ali.BookARide(Currrent,Destination,true);
    double price=Zain.AcceptRide( BookedRide ,(float) 263.4);
    Payments RidersPayment=Ali.PayPrice(price);


    Zain.AcceptPayment(RidersPayment);



    Zain.DisplayProfile();
    Ali.DisplayProfile();
}
