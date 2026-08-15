public class BankTransfer extends Payment{

    public BankTransfer(double amount){
        super(amount);
    }
    
    @Override
    void makePayment(){
        System.out.println("Processing Bank Transfer...");
    }
}