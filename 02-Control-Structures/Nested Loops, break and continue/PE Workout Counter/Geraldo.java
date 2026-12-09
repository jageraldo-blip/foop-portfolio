import java.util.Scanner;

public class Geraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String exercise = input.nextLine().trim();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        int totalReps = 0;
        
        for (int s = 1; s <= sets; s++) {
            System.out.print("Set " + s + ":");
            for (int r = 1; r <= reps; r++) {
                System.out.print(" " + r);
            }
            System.out.println();
            totalReps += reps;
        }
        
        System.out.println("Total Reps: " + totalReps);
        input.close();
    }
}