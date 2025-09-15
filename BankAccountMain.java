class BankAccount{
   private int balance;


   public int getBalance(){
    return balance;
   }

   public void setBalance(int balance){
        this.balance = balance;
   }

   public void withDraw(int amount){
    if(amount >0 && amount <= balance){
        setBalance(balance - amount);
        System.out.println("Withdraw of Rs: "+amount+" Successfully");
    }
    else{
       System.out.println("Invalid Withdrawal amount"); 
    }
   }
}

public class BankAccountMain{
    public static void main(String []args){
        BankAccount account = new BankAccount();
        account.setBalance(5000);
        System.out.println("Account Balance: "+account.getBalance());
        account.withDraw(2000);
    }
}