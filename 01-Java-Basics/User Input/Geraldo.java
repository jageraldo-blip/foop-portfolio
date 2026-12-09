import java.util.Scanner;
public class Geraldo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double WW_WEIGHT = 0.20;
        final double PT_WEIGHT = 0.50;
        final double EXAM_WEIGHT = 0.30;
        final double PASSING_RATE = 75.00;
        
        String name = input.nextLine();
        double ww = input.nextDouble();
        double pt = input.nextDouble();
        
        double gradeBeforeExam = (ww * WW_WEIGHT) + (pt * PT_WEIGHT);
        double examNeeded = (PASSING_RATE - gradeBeforeExam) / EXAM_WEIGHT;
        double highestGrade = gradeBeforeExam + (100 * EXAM_WEIGHT);
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestGrade);
    }
}