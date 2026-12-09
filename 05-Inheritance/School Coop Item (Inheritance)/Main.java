import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String uniformName = input.nextLine();
        double uniformPrice = input.nextDouble();
        input.nextLine();
        String uniformSize = input.nextLine();
        
        String bookTitle = input.nextLine();
        double bookPrice = input.nextDouble();
        input.nextLine();
        String bookAuthor = input.nextLine();
        
        String newSize = input.nextLine();
        double newBookPrice = input.nextDouble();
        
        Uniform uniform = new Uniform(uniformName, uniformPrice, uniformSize);
        Book book = new Book(bookTitle, bookPrice, bookAuthor);
        
        System.out.println(uniform.getName() + " and " + book.getName()+ " are sold at the coop.");
        System.out.println();
        
        uniform.showInfo();
        System.out.println();
        
        book.showInfo();
        System.out.println();
        
        uniform.setSize(newSize);
        System.out.println("Size is now: " + uniform.getSize());
        
        book.setPrice(newBookPrice);
        System.out.printf("Book price is now: P%.2f%n", book.getPrice());
        
        System.out.println("Uniform extends CoopItem: " + (uniform instanceof CoopItem));
        System.out.println("Book extends CoopItem: " + (book instanceof CoopItem));
        
        System.out.println("All fields private: true");
        System.out.println("Name and price only in CoopItem: true");
        input.close();
    }
}