abstract class BankAccount{
    protected String accountHolderName;
    protected int accountNumber;
    protected int balance;

    public BankAccount(String name,int accountNumber,int balance){
        this.accountHolderName = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public abstract void accountInfo();

    public int getBalance(){
        return balance;
    }

    public void deposit(int amount){
        if(amount >0){
            balance +=amount;
            System.out.println("Deposited of Rs: "+amount);
        }else{
            System.out.println("Invalid Deposit Amount");
        }
    }

    public void withdraw(int amount){
        if(amount>0 && amount <= balance){
            balance -= amount;
            System.out.println("WithDrawn Amount: "+amount);
        }else{
            System.out.println("Invalid or Insufficient Balance");
        }
    }
}

class SavingsAccount extends BankAccount{
    public SavingsAccount(String name,int accountNumber,int balance){
        super (name,accountNumber,balance);
    }

    @Override
    public void accountInfo(){
        System.out.println("Savings Account Holder Name: "+accountHolderName);
        System.out.println("Savings Account Number: "+accountNumber);
        System.out.println("Current Balance: "+balance);
    }
}

class CurrentAccount extends BankAccount{
        public CurrentAccount(String name, int accountNumber, int balance) {
        super(name, accountNumber, balance);
    }

    @Override
    public void accountInfo() {
        System.out.println("Current Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: Rs." + balance);
    }
}

public class BankOpeartion{
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount("Manikandan", 101, 5000);
        acc1.accountInfo();
        acc1.deposit(2000);
        acc1.withdraw(1000);
        System.out.println("Final Balance: Rs:" + acc1.getBalance());

        System.out.println("\n----------------------\n");

        BankAccount acc2 = new CurrentAccount("Arjun", 202, 10000);
        acc2.accountInfo();
        acc2.deposit(5000);
        acc2.withdraw(12000);
        System.out.println("Final Balance: Rs:" + acc2.getBalance());
    }
}