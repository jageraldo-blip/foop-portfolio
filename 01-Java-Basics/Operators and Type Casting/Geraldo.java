public class Geraldo{
    public static void main(String[] args){
        int seconds = 4000;
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;
        
        double average = (double) (score1 + score2 + score3) / 3;
        boolean isEven = seconds % 2 == 0;
        
        System.out.println(seconds + "seconds = " + hours + " hr " + minutes + " min " + remainingSeconds + " sec");
        System.out.println("Average of " + score1 + " , " + score2 + " , " + score3 + " = " + average);
        System.out.println("Is " + seconds + " even? " + isEven);
    }
    
}