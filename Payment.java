public abstract class Payment{
    protected double amount; 

    public Payment(double amount){
        this.amount = amount;
    }
    
    abstract void makePayment();

    void showAmount(){
        System.out.println("Amount: " + amount);
    }
}