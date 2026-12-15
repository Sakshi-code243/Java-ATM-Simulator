import java.util.*;
public class ATM{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        float Balance = 5000;

       while(true){
         System.out.println("Enter 1 for Check Balance\n 2 for Deposite\n 3 for Wuthdraw\n 4 for exit : ");
        int button=sc.nextInt();

        switch(button){
         
            case 1: System.out.println("Your Bank Balnace is : 5000");
            break;
            case 2: System.out.println("Enter your Deposite Amount : ");
                         float Deposite_Amount = sc.nextFloat();
                         Balance = Balance + Deposite_Amount;
                    System.out.println("Updated amount is:" + Balance);
            break;
            case 3: System.out.println("Enter your Withdraw Amount : ");
                        float Withdraw_Amount = sc.nextFloat();
                         if(Withdraw_Amount <= Balance){
                            Balance = Balance - Withdraw_Amount;
                     System.out.println("Updated amount is:" + Balance);
                         }
                         else{
                            System.out.println("Insufficient Balance");
                         }
            break;
            case 4: System.out.println("Exit\n THANKYOU");
            return;
            default : System.out.println("Sorry you choose wrong button");
        }
       }
    }
}