public class CardPayment extends Payment{

    public CardPayment(double amount){
        super(amount);
    }
    
    @Override
    void makePayment(){
        System.out.println("Processing Card Payment...");
    }
}