import java.util.Random;  // import random class
import java.util.Scanner;

public class random_class_numbers {
    public static void main (String[] args) {

        // Generate random numbers

        Random random = new Random();

        int number = 0;
        double big_number = 0;
        boolean isHead;

        number = random.nextInt(1,7); // (1, 6) it will generate only 1 to 5 not 6
        big_number = random.nextDouble(1.5, 101.50); //it will generate between 0 and 1 if it is not written in the bracket;
        isHead = random.nextBoolean();

        System.out.println(number);
        System.out.println(big_number);
//        System.out.println(isHead);

        if(isHead){
            System.out.println("Heads");
        } else {
            System.out.println("TAILS");
        }
    }
}
