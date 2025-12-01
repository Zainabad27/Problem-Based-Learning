public class Payments {
    private Driver PaymentReciever;
    private Rider Payer;
    private double Price;
    public Payments(Rider Payer, double Price) {

        this.Payer = Payer;

        this.Price = Price;


    }

    public void SetDriver(Driver PaymentReciever){
        this.PaymentReciever = PaymentReciever;
    }



    public Driver getPaymentReciever() {
        return PaymentReciever;

    }

    public Rider getPayer() {
        return Payer;
    }

    public void payPrice(double Price) {
        this.Price = Price;
    }
    public double getPrice() {
        return Price;
    }




}
