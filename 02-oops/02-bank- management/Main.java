public class Main {
    public static void main(String[] args) {
        
        // creating object of class Account 
        Account acc1 = new Account("Rahul", 121, 5500.0);

        acc1.depositAmount(500);
        acc1.withdrawAmount(200);
        acc1.displayDetails();
    }
    
}
