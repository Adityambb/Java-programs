import java.util.Scanner;
import java.util.Random;

public class Java_Math {
    public static void main (String[] args) {

        Scanner scanner = new Scanner(System.in);

//        Random random = new Random();
//        System.out.println(Math.PI);
//        System.out.println(Math.E);
//
//        double result = 0;
//
//        result = Math.pow(2, 3);
//        result = Math.abs(-5);
//        result = Math.sqrt(4);
//        result = Math.round(3.141);
//        result = Math.ceil(3.14);
//        result = Math.floor(3.14);
//        result = Math.max(10, 20);
//        result = Math.min(10, 20);
//
//        System.out.println(result);


        // EXERCISE

        // HYPOTENUSE C = Math.sqrt(a² + b²);

//        double a;
//        double b;
//        double c;
//
//        System.out.print("Enter the length of side A: ");
//        a = scanner.nextDouble();
//
//        System.out.print("Enter the length of side B: ");
//        b = scanner.nextDouble();
//
//        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
//
//        System.out.println("So the HYPOTENUSE of the right angled triangle is: " + c);


        // EXERCISE 2

//        CIRCUMFERENCE = 2 * Math.PI * radius;
//        area = Math.PI * Math.pow(radius, 2)
//        volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);

        double circumference;
        double area ;
        double volume;
        double radius;

        System.out.print("Enter Radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;
        area = Math.PI * Math.pow(radius, 2);
        volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);

        System.out.printf("The circumference is: %.1fcm\n", circumference);
        System.out.printf("The area is %.2fcm²\n", area);
        System.out.printf("The volume is %.3fcm³\n", volume);

        scanner.close();

    }
}
