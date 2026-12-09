import java.util.Scanner;

public class Geraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("How many grade will you input? ");
        int n = input.nextInt();
        
        int[] grades = new int[n];
        
        int pass = 0;
        int fail = 0;
        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = input.nextInt();
            
            if (grades[i] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.println("Results:");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
        input.close();
        
    }
}