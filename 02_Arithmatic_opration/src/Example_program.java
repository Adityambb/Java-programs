import java.util.Scanner;

public class Example_program {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What Item would you like to buy? : ");
        item = scanner.nextLine();

        System.out.print("What is the price of each? : ");
        price = scanner.nextDouble();

        System.out.print("How many would you like? : ");
        quantity = scanner.nextInt();

        total = price * quantity;

        System.out.println(total);

        scanner.close();


    }
}
