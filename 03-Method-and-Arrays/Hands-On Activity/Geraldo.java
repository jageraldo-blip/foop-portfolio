import java.util.Scanner;

public class Geraldo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] numbers = new int[5];
        
        for( int i = 0; i < 5; i++) {
            numbers[i] = input.nextInt();
        }
        
        System.out.println("Your favorite numbers are:");
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Number " + (i + 1) + ": " + numbers[i]);
        }
        
        input.close();
    }
}