import java.util.Scanner;


public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        char currency = 'R';
        int quantity;

        System.out.print("What item would you like to purchase? ");
        item = scanner.nextLine();

        System.out.print("How much does it cost? ");
        price = scanner.nextDouble();

        System.out.print("How many items would you like to have? ");
        quantity = scanner.nextInt();

        double total = price * quantity;
        System.out.println("You have bought " + quantity + " " + item + "/s");
        System.out.println("And the total is: " + currency + total);

        scanner.close();
    }
}
