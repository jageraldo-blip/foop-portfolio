import java.util.Scanner;

public class Geraldo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.5;
        
        String name = input.nextLine();
        double w = input.nextDouble();
        double h = input.nextDouble();
        
        double hMeters = h / 100.0;
        double bmi = w / (hMeters * hMeters);
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b%n", name, w, hMeters, bmi, normal);
    }
   
}
    
        
        
  
