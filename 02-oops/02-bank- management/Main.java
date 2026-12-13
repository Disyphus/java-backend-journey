public class Main {
    public static void main(String[] args) {
        
        // creating object of class Account 
        Account acc1 = new Account("Rahul", 121, 5500.0);

        acc1.deposit(500);
        acc1.withdraw(200);
        acc1.displayDetails();

        System.out.println(acc1.getAccountBalance());
        
        acc1.setAccountHolder("Raj");

        System.out.println(acc1.getAccountHolder());
    }
}
