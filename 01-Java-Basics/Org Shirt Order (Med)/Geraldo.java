import java.util.Scanner;

public class Geraldo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        final double PRICE = 285.00;
        final int PACK_SIZE = 5;
        
        int shirts = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String size = sc.nextLine();
        double paid = sc.nextDouble();
        
        char sizeLetter = size.charAt(0);
        int packs = shirts / PACK_SIZE;
        int loose = shirts % PACK_SIZE;
        double totalCost = shirts * PRICE;
        double balance = totalCost - paid;
        int percentPaid = (int) ((paid / totalCost) * 100);
        boolean fullyPaid = paid >= totalCost;
        
        System.out.printf("Buyer : %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b", name, sizeLetter, shirts, packs, loose, totalCost, paid, balance, percentPaid, fullyPaid);
    }
}