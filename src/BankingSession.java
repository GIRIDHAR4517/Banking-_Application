import java.io.IOException;
import java.util.Scanner;

public class BankingSession implements Runnable{
    private final Bank  account;
    private final Bank targetAccount;
    public BankingSession(Bank account,Bank targetAccount){
        this.account = account;
        this.targetAccount=targetAccount;
    }
    @Override
    public void run()  {
        int choice =1;
        Scanner sc = new Scanner(System.in);
        System.out.println("********************************************");
        System.out.println("               🙏 WELCOME 🙏                ");
        System.out.println("********************************************");
        do{
            System.out.println("***************************");
            System.out.println("Enter 1 for deposit");
            System.out.println("Enter 2 for withdraw");
            System.out.println("Enter 3 to see balance");
            System.out.println("Enter 4 for transfer Money");
            System.out.println("Enter 5 to get Account Holder Name");
            System.out.println("Enter 6 to get Transaction History");
            System.out.println("Enter 7 to delete Transaction History");
            System.out.println("Enter 8 to exist");
            System.out.println("***************************");

            System.out.print("Enter Your Choice :- ");
            int option = sc.nextInt();

            switch (option){
                case 1 -> {
                    System.out.print("Enter Amount to Deposit :- ");
                    double amount = sc.nextDouble();
                    account.deposit(amount);
                }
                case 2->{
                    System.out.print("Enter Amount to withdraw :- ");
                    double amount = sc.nextDouble();
                    account.withdraw(amount);
                }
                case 3 -> {
                    System.out.println("*************************");
                    System.out.println("Account Balance :- "+account.showBalance());
                    System.out.println("*************************");
                }
                case 4 -> {
                    System.out.print("Enter Amount to transfer :- ");
                    double amount = sc.nextDouble();
                    account.transferMoney(targetAccount , amount);
                }
                case 5 -> System.out.println("Account HolderName :- "+ account.getAccountHolderName());
                case 6 -> {
                    System.out.println("**********Transaction History**********");
                    try {
                        System.out.println(account.transactionHistory());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("****************************************");
                }
                case 7 -> account.deleteHistory();
                case 8 -> {
                    try{
                        account.saveBalance();
                    }catch (IOException e){
                        System.out.println(e.getMessage());
                    }
                    choice=0;
                }
                default -> System.out.println("Enter Valid Option");
            }
        }while (choice!=0);
        System.out.println("********************************");
        System.out.println("Thank you Have a Good Day 😊 ");
        System.out.println("********************************");
    }


}

