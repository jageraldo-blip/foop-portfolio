import java.util.Scanner;
public class Geraldo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double BOAT_FARE = 30.00;
        final double ENTRANCE_FEE = 150.00;
        final double COTTAGE = 1500.00;
        
        String leader = input.nextLine();
        int people = input.nextInt();
        int travelTime = input.nextInt();
        double budget = input.nextDouble();
        
        double boatCost = people * BOAT_FARE * 2;
        double entranceCost = people * ENTRANCE_FEE;
        double totalCost = boatCost + entranceCost + COTTAGE;
        double perPerson = totalCost / people;
        
        int hours = travelTime / 60;
        int minutes = travelTime % 60;
        
        boolean withinBudget = perPerson <= budget;
        
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%n");
        System.out.printf("Leader: %s%n", leader);
        System.out.printf("Group Size: %d%n", people);
        
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatCost);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceCost);
        System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE);
        System.out.printf("%-14s%12.2f%n", "Total", totalCost);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        
        System.out.printf("Travel Time: %d hr %d min%n", hours, minutes);
        System.out.printf("Within Budget: %b%n", withinBudget);
    }
}