import java.util.Scanner;

public class If_else {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        // if statement = performs block of code if its condition is true
        // '=' for assignment
        // '==' for comparison
        int age = 0;
        String name;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("What is your age? : ");
        age = scanner.nextInt();

        // Group 1
        if (name.isEmpty()){  // or we can also write if(name == "")
            System.out.println("You didn't enter your name!");
        } else {
            System.out.println("Hello " + name + "!");
        }

        // Group 2
        if (age >= 18){
            System.out.println("You are an ADULT");
        } else if (age <= 0) {
            System.out.println("You haven't been born yet");
        } else {
            System.out.println("You are still a KID");
        }

        scanner.close();
    }
}
