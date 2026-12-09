import java.util.Scanner;

public class Geraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double balance = input.nextDouble();
        int choice;
        
        do {
            choice = input.nextInt();
            
            switch (choice) {
                case 1:
                    double cashIn = input.nextDouble();
                    balance += cashIn;
                    
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                    
                case 2:
                    double payment = input.nextDouble();
                    
                    if (balance >= payment) {
                        balance -= payment;
                        
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                    
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                    
                case 4:
                    System.out.println("Thank you!");
                    break;
                
                default:
                    System.out.println("Invalid choice.");
            
            }
       
        } while (choice !=4);
        
        System.out.printf("Final Balance: P%.2f%n", balance);
        input.close();
    }
}