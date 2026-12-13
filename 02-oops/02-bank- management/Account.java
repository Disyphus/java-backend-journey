public class Account {
    private String accountHolder ; 
    private int accountNumber ; 
    private double accountBalance;

    public Account(String holder , int number , double balance)
    {
        this.accountNumber = number;
        this.accountBalance = balance;

        if(balance <= 0 ){
            this.accountBalance = 0.0;
        }
        else{
            this.accountHolder = holder;
        }
       
    }

    public void deposit(double amount){
       // validate input 
       if(amount <= 0 ){
          System.out.println("Invalid deposit amount");
          return ;
       }

       this.accountBalance += amount;
    }

    public void withdraw(double amount){
        // valid input 
        if(amount <= 0 ){
            System.out.println("Invalid withdraw amount");
            return; 
        }

        if(amount > this.accountBalance){
            System.out.println("Insufficient Balance");
            return;
        }

        this.accountBalance -= amount;
    }

    public void displayDetails(){
        System.out.println("Account Holder : " + this.accountHolder);
        System.out.println("Account Number : " + this.accountNumber);
        System.out.println("Current Balance : " + this.accountBalance);
    }


    // getters 
    public int getAccountNumber(){
        return this.accountNumber;
    }
    public String getAccountHolder(){
        return this.accountHolder;
    }
    public double getAccountBalance(){
        return  this.accountBalance;
    }

    //setters 
    public void setAccountHolder(String name){
        this.accountHolder = name;
    }
}
