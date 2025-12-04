import java.util.Scanner; // import util to take input from the user
//         package class

public class User_Input_01 {

    public static void main (String[] args){
        //Scanner: A Scanner is an object that allows to accept user input in java

        Scanner scanner = new Scanner(System.in);
    //  class    object

//        System.out.println("Enter Your name: ");
//        String name = scanner.nextLine(); // for string
//
//        System.out.println("What's Your age: ");
//        int age = scanner.nextInt(); // for int
//
//        System.out.println("What's Your GPA: ");
//        double gpa = scanner.nextDouble();
//
//        System.out.println("Are you a student? (true/fale): ");
//        boolean isStudent = scanner.nextBoolean();
//
//        System.out.println("Hello " + name);
//        System.out.println("Your age is " + age);
//        System.out.println("Your GPA is :" + gpa);
//        System.out.println("student is: " + isStudent);



        // common problem

//        System.out.print("Enter your age: ");
//        int ages = scanner.nextInt(); // it will cause some problem as new input take \n as an input
//        scanner.nextLine(); // so this is the method to deal with the problem
//
//        System.out.print("Enter Your favourite color: ");
//        String color = scanner.nextLine();
//
//        System.out.println("You are " + ages + " Years old");
//        System.out.println("You like the color " + color);


        //Exercise:

        // calculate the area of a rectangle-----

        // Scanner scanner = new Scanner(System.in);
        double width = 0;
        double height = 0;
        double area = 0;

        System.out.print("Enter the Height: ");
        height = scanner.nextDouble();

        System.out.print("Enter the width: ");
        width = scanner.nextDouble();

        area = height*width;

        System.out.println("Area of rectangle = " + area + " CM²"); // for CM² press (alt + 0178)


        scanner.close();
    }
}

