import java.util.Scanner;

public class Sbi extends Bank{
    static final String username = "Giri";
    static final int pin =9392;
    public static boolean login(String user , int password){
        return username.equals(user) && pin == password;
    }
    public Sbi(long accountNumber , String ifscCode , String accountHolderName){
      super(accountNumber ,ifscCode , accountHolderName );
    }
    public static void main(String[] args) throws  InterruptedException {

        Scanner sc = new Scanner(System.in);
        Bank acc1 = new Sbi(3674428445L,"SBIN0000843","NEELAM GIRIDHAR");
        Bank acc2 = new Sbi(358729937L, "SBIN0000843","Naruto Uzumaki");
        System.out.println("Please Login to Continue.....");

        System.out.print("Enter Username :- ");
        String uname = sc.next().trim();
        System.out.print("Enter Pin :- ");
        int pincode = sc.nextInt();

        BankingSession b1 = new BankingSession(acc1 ,acc2);
        BankingSession b2 = new BankingSession(acc2 ,acc1);
        Thread t1 = new Thread(b1 ,"t1");
        Thread t2 = new Thread(b2 , "t2");

        if(login(uname ,pincode)){
            t1.start();
            t1.join();
            t2.start();
//
        }else{
            System.out.println("Invalid credentials try again ... ");
        }
    }

}
