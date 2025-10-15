import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Bank {
    private double balance =0.0;
    private final long accountNumber;
    private final String ifscCode;
    private final String accountHolderName;


    public Bank(long accountNumber , String ifscCode , String accountHolderName) {
        this.accountHolderName = accountHolderName;
        this.ifscCode =ifscCode;
        this.accountNumber =accountNumber;

        try(BufferedReader br = new BufferedReader(new FileReader("./BalanceSheet.txt"))){
            String line;
            while ((line=br.readLine())!= null){
                this.balance =Double.parseDouble(line);
            }
        }catch (IOException | NumberFormatException e){
            System.out.println("No Previous balance found");
            this.balance=0.0;
        }
    }


    public synchronized void  deposit(double amount){
        if(amount<=0) {
            try{
                this.transactionWriter("Tried to do Invalid Deposit❌ ",amount);
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            System.out.println("Need amount more than 0 for deposit");
        }
        else{

            try{
                this.transactionWriter("deposit" , amount);
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            this.balance+=amount;

            System.out.println(" ✅Deposit Successful");
            System.out.println("***********************************");
            System.out.println("Current balance :- "+ balance);
            System.out.println("***********************************");
        }
    }

    public synchronized boolean withdraw(double amount){
        if(amount<=0 ){

            try{
                this.transactionWriter("Tried to do Invalid Withdraw❌ ",amount);
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            System.out.println("Amount must be greater than Zero");
        }
        else if (amount>balance) {
            try{
                this.transactionWriter("Tried to do Invalid Withdraw❌ ",amount);
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            System.out.println("Amount must be less than or equal to balance");

        }
        else {
             this.balance-=amount;

            try{
                this.transactionWriter("withdraw" , amount);
            }catch (IOException e){
                System.out.println( e.getMessage());
            }
            System.out.println("✅Withdraw Successful");
            System.out.println("***********************************");
            System.out.println("Current balance :- "+ balance);
            System.out.println("***********************************");
            return true;
        }
        return  false;
    }
    public double showBalance(){
        return this.balance;
    }

    public synchronized void transferMoney(Bank acc , double amount){

        if(this.withdraw(amount)){
            System.out.println("Transferring Amount ....");
            acc.deposit(amount);

            try{
                this.transactionWriter("Transferred into "+acc.accountNumber , amount);
            }catch (IOException e){
                System.out.println( e.getMessage());
            }
        }else {
            try{
                this.transactionWriter("Tried to Transfer invalid amount ❌" , amount);
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
            System.out.println("❌Transfer Failed Please Check the amount");
        }

    }
    public  String getAccountHolderName(){
        return accountHolderName;
    }

    public synchronized void transactionWriter(String type , double amount) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timeStamp = now.format(formatter);

        File file = new File("./Transactions.txt");
        if(!file.exists()) System.out.println(file.createNewFile());

        try( BufferedWriter bw = new BufferedWriter(new FileWriter(file,true))){
            bw.write(type+" = "+amount+ " "+timeStamp+"\n");
        }
    }

    public synchronized String transactionHistory() throws IOException {
        File f = new File("./Transactions.txt");
        StringBuilder history = new StringBuilder();
        String line;
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            while ((line = br.readLine()) != null) {
                history.append(line).append("\n");
            }

        }
        return history.toString();
    }

    public  void deleteHistory(){
        try{
            FileWriter fr = new FileWriter("./Transactions.txt");
            fr.write("");
            fr.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }

    public synchronized void saveBalance() throws IOException{
        File f = new File("./BalanceSheet.txt");
        if(!f.exists()) f.createNewFile();

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(f ))){
            bw.write(String.valueOf(balance));
        }
    }





}
