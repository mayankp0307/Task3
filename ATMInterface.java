import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initial) {
        this.balance = initial;
    }

    public double fetchBalance() {
        return balance;
    }

    public void credit(double amount) {
        balance += amount;
    }

    public boolean debit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class ATMMachine{
    private BankAccount clientAccount;
    private Scanner console=new Scanner(System.in);
    public ATMMachine(BankAccount account)
    {
        this.clientAccount=account;
    }
    public void run(){
        boolean active=true;
        System.out.println("-----------Simple ATM Interface------------");

        while(active){
            System.out.println("\nSelect an action to be performed: ");
            System.out.println("1 Withdraw");
            System.out.println("2 Deposit");
            System.out.println("3 Check Balance");
            System.out.println("4 Exit");
            System.out.println("Enter Choice: ");
            int option=console.nextInt();

            switch(option) {
                case 1:
                    doWithdraw();
                    break;
                case 2:
                    doDeposit();
                    break;

                case 3:
                    showBalance();
                    break;

                case 4:
                    System.out.println("Thank you");
                    active=false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1,2,3,4");
            }
        }
    }

    private void doWithdraw()
    {
        System.out.println("Enter amount to withdraw: ");
        double amount=console.nextDouble();

        if(amount<=0)
        {
            System.out.println("Amount must be a positive value.");
            return;
        }
        if(clientAccount.debit(amount)){
            System.out.println("Transaction approved. Take the cash");
        } else {
            System.out.println("Failed: Not enough money or invald amount");
        }

    }

    private void doDeposit()
    {
        System.out.println("Enter amount to deposit: ");
        double amount=console.nextDouble();
        if(amount<=0){
            System.out.println("Amount must be a positive value:");
            return;
        }

        clientAccount.credit(amount);
        System.out.println("Deposit Successful.");
    }


    private void showBalance()
    {
        System.out.println("Current Account balance is: "+clientAccount.fetchBalance());
    }
}
public class ATMInterface {

    public static void main(String[] args) {

        BankAccount userAccount = new BankAccount(8500.50);

        ATMMachine atm = new ATMMachine(userAccount);

        atm.run();
    }
}