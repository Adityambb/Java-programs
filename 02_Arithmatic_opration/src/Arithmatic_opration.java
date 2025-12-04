import java.util.Scanner;

public class Arithmatic_opration {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Arithmetic Operators

        int x = 25;
        int y = 2;
        int z;

//        z = x + y;
//        z = x % y;
//        System.out.println(z);

        //Augmented Assignment Operators

//        x = x + y; // or
//        x += y;
//        System.out.println(x);

        // Increment and Decrement Operators
//        x += 1; // or
//        x++;
//        System.out.println(x);

        // Order of OPERATIONS [B-O-D-M-A-S]

        double result = 34.1+4-5*(5+(4-2*(8/2.5)));
        System.out.println(result);

        scanner.close();

    }

}
