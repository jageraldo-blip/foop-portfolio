import java.util.Scanner;

public class Geraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String itemName = input.nextLine();
        double price = input.nextDouble();
        double weeklySavings = input.nextDouble();
        double totalSavings = 0;
        int weeks = 0;
        
        while (totalSavings < price) {
            weeks++;
            totalSavings += weeklySavings;
            
            System.out.printf("Week %d: P%.2f%n", weeks, totalSavings);
        }
        
        double extraMoney = totalSavings - price;
        
        System.out.println("Item: " + itemName);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
        input.close();
    }
}