import java.util.Scanner;

public class LibraryFineChecker{
    public static void main(String[] args){
        
        Scanner input = new Scanner(System.in);
    
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int daysOverdue = input.nextInt();
    
        double ratePerDay;
    
        if (type == 'R'){
            ratePerDay = 20.00;
        } else if (type == 'F'){
            ratePerDay = 10.00;
        } else{
            ratePerDay = 5.00;
        }
    
        double fine = daysOverdue * ratePerDay;
        String borrowing;
    
        if (fine >= 100.00){
            borrowing = "Suspended";
        } else{
            borrowing = "Allowed";
        }
    
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.println("Borrowing: " + borrowing);
        input.close();
    }

}