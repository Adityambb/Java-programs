import java.util.HashMap;
import java.util.Scanner;
import java.util.Arrays;

public class substring_method {
    static Scanner scanner = new Scanner(System.in);
    static int x = 2; // CLASS SCOPE
    public static void main (String[] args) throws InterruptedException {
        // .substring() = A method used to extract a portion of string
        //                  .substring(start, end)
//        ternary operator ? = Return 1 of 2 values if a condition is true
//        variable = (condition) ? ifTrue : ifFalse;

//        Enhanced switch = A replacement to many else if statement
//        (java14 feature)

//        logical operators helps us to check or modify more then one condition
//        && || !

//        while loop = repeat some code forever while some condition remains true

//        for loop = execute some code a CERTAIN amount of time
//        for (int i = 10; i>0; i--){
//            System.out.println(i);
//            Thread.sleep(1000);
//        }
//        System.out.println("HAPPY NEW YEAR");

//        break = break out of a loop (STOP)
//        continue = skip current iteration of a loop (skip)

//        nested loop = A loop inside another loop
//                      used often with matrices or dsa


//        method = a block of reusable code that is executed when called ()
//        String name = "Bro";
//        int age = 20;
//        hpb(name, age);
//        System.out.println(square(3));
//        System.out.println(full_name("Aditya", "Kumar"));



//        overloaded methods = methods that share the same name
//                             But different parameters
//                             signature = name + parameters
//        System.out.println(add(2, 3, 4));



//        variable scope = where a variable can be accessed
//        local and class
//        int x = 2; // LOCAL SCOPE




//        ARRAY = a collection of values of the sme data type
//                * think of it a variable that can store more then one value *
//                  it follows the category of a Reference datatype
//        Example
        String[] fruits = {"Apple", "Orange", "Banana"};
//        fruits[0] = "Pineapple";
//        int numOfFruits = fruits.length;
//        System.out.println(fruits[0]);
//        System.out.println(numOfFruits);
//        for (int i = 0; i < numOfFruits; i++){
//            System.out.print(fruits[i] + " ");
//        }
//        Arrays.sort(fruits);
////        // ENHANCED FOR LOOP
//        for (String fruit: fruits){
//            System.out.print(fruit + " ");
//        }

////      // taking user input in an array
//        String[] food = new String[3];
//        food[0] = "pizza";
//        System.out.println(food[0]);

////      How to search through the element in an Array
//        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};
//        int target = 2;
//        for (int i = 0; i<numbers.length; i++){
//            if (target == numbers[i]){
//                System.out.println("Number found at index " + i);
//                break;
//            }
//        }
//        String target = "Apple";
//        for (int i = 0; i<fruits.length; i++){
//            if (fruits[i].equals(target)){
//                System.out.println(i);
//                break;
//            }
//        }



////    varargs = allows a method to accept a varying # of arguments
////              makes methods more flexible, no need for overloaded methods
////                java will pack the argument into an array
////                ... (ellipsis)
//        System.out.println(add(1, 2, 3, 4));




////    2D = An Array where each element is an Array
////    Useful for storing a matrix of data
//        String [] fruit = {"Apple", "Orange", "Mango"};
//        String [] vegitables = {"potato", "Tomato", "carrot"};
//        String [] meat = {"Fish", "pork", "beef"};
//
//        String [][] groceries = {fruit, vegitables, meat};
//        groceries[0][0] = "Graps";
//
//        for (String[] food: groceries){
//            for (String foods: food){
//                System.out.print(foods + " ");
//            }
//            System.out.println();
//        }



////    ##############################
////    OBJECT ORIENTED PROGRAMMING
////    ##############################

//        OBJECT = An entity holds data ( it has attributes) it can have things
//                    and can perform actions (methods) it can do things
//                    it is a reference data type
//        class = a class consern as a blueprints that can create objects
//        Car car = new Car();
//        System.out.println(car.model);
//        car.Start();


        ////    ##############################
        ////    CONSTRUCTOR
        ////    ##############################
//        CONSTRUCTOR = A special method to initialize objects
//                        You can pass arguments to the constructor
//                      and setup initial values
//        Student student1 = new Student("Rahul", 30, 3.9);
//        System.out.println(student1.name);
//        student1.study();



        ////    ##############################
        ////    OVERLOADED CONSTRUCTORS
        ////    ##############################
//        OVERLOADED CONSTRUCTORS = Allow a class to have multiple constructors.
//                                  With different parameter lists.
//                                  Enable objects to be initialized in various ways
//                                          by passing a various amounts of arguments.
//        User user1 = new User("Aditya");
//        User user2 = new User("Rahul", "jhg@gmail.com");
//        User user3 = new User();
//        System.out.println(user1.username);
//        System.out.println(user2.email);
//        System.out.println(user3.username);



        ////    ##############################
        ////    ARRAY OF OBJECTS
        ////    ##############################
//        Car car1 = new Car("Mustang", "Red");
//        Car car2 = new Car("Ford", "black");
//        Car car3 = new Car("Lamborghini", "white");
        //        car1.drive();
//        Car[] cars = {car1, car2, car3};
//        Car[] cars = {new Car("Mustang", "Red"),
//                        new Car("Ford", "black"),
//                        new Car("Lamborghini", "white")};
//        for (Car car : cars){  // or for (int i = 0; i < cars.length; i++)
//            car.drive();   // with for loop -- cars[i].drive()
//        }



        ////    ##############################
        ////    USE OF STATIC KEYWORD IN A CLASS
        ////    ##############################
//        STATIC = makes a variable of method belong to a class
//                  rather than to any specific object.
//                  commonly used for utility methods or shared resources.
//        Friends friend1 = new Friends("Rahul");
//        Friends friend2 = new Friends("Aditya");
//        System.out.println(friend1.NumOfFriends);
//        System.out.println(friend2.NumOfFriends);
//        as the output of both the number of friends are 1
//        so we need static keyword to make them use in the same
//        like the different constructor started using the different noOfFriends variable for their own
//        so we need static keyword to make them use in one
//        System.out.println(Friends.NumOfFriends);
//        Friends.totalNum();



        ////    ##############################
        ////    INHERITANCE
        ////    ##############################
//        INHERITANCE = One class inharits the attributes and methods
//                      from another class.
//                      Child <- Parents
////                 MULTI LEVEL OF INHERITANCE
//                      Child <- Parents <- grandparents
//                      it can be made just as making child of a parents
//                      Ex: public class Dog "extends" Animal{}
//        Dog dog = new Dog(); // taking its attributes from Animal class
//        Cat cat = new Cat();
//        System.out.println(cat.isAlive);
//        System.out.println(dog.isAlive);
//        dog.eat();
//        System.out.println(dog.lives);
//        cat.speak();



        ////    ##############################
        ////    SUPER CONSTRUCTOR
        ////    ##############################
//        SUPER = Refers to the parents class (subclass <- superclass)
//                used in constructors and method overriding
//                calls the parent constructor to initialize attributes
////                super keyword is used to bring the attributes from its parents class
////                Example: Kids(String first, String last, double v) {
///                             super(first, last);  super keyword brings the first and last name from its parent class
///                             this.gpa = gpa;
//        Person person = new Person("Aditya", "Kumar");
//        person.fullName();
//        Kids kids = new Kids("Rahul", "Yadav", 9.5);
//        kids.fullName();



        ////    ##############################
        ////    METHOD OVERRIDING
        ////    ##############################
//        METHOD OVERRIDING = When a subclass provides its own
//                            implementation of a method that is already defined.
//                            Allows the code reusability and give specific implementation.
//        Dog dog = new Dog();
//        Owl owl = new Owl();
//        Fish fish = new Fish();
//        owl.move();


        ////    ##############################
        ////    .toString() Method
        ////    ##############################
//        .toString = Method inherited from the Object class.
//                    used to return a string representation of an object.
//                    By default, it returns a hash code as a unique identifire.
//                    it can be overridden to provide meaningful details.
//              System.out.println(car) // this will print the hash code
//              to print through the same line of code we need to write
//              in the other class
//              @Override
//              public String toString(){
//                  return this.color + " " + this.model;
//              }



        ////    ##############################
        ////    ABSTRACTION
        ////    ##############################
//        ABSTRACTION = used to define abstract classes.
//                      abstraction is the process of hiding implementation details
//                      and showing only the essential features;
//                      Abstract classes can't be instantiated directly
//                      Can contain 'abstract' methods (which must be implemented)
//                      Can contain 'concrete' methods (Which are inherited)
//        public abstract class Shape{} // this is how to use abstract in class
//                  to call it in main class
//        Shape shape = new Shape(); // we can't call by this abstract do not allow this
//        we can only call the child of the abstract class
//        Circle circle = new Circle() {} // it is the child of the Shape class
//          in parent class we need toi write
//            abstract double area(){} // ABSTRACT
//        THEN IN CHILDREN WE NEED TO WRITE
//        @Override
//        double area() { return 0;}



        ////    ##############################
        ////    INTERFACE
        ////    ##############################
//        To use this in a child class rether then extend method use 'implement' method
//        INTERFACE = A blueprint for a class that specifies  a set of abstract methods
//                    that implementing class must define.
//                    supports multiple inheritance.
//                    it can have multiple parents.
//        instead of making class file we need to make INTERFACE file
//        public interface prey{}
///       to use this make a class
//        public class Rabbit implements Prey {
//        @override
//        public void flee(){
///       in main class
//        Rabbit rabbit = new Rabbit();
//        rabbit.flee();



        ////    ##############################
        ////    POLYMORPHISM
        ////    ##############################
//        POLYMORPHISM = "POLY" = 'MANY'
//                        "MORPH" = "SHAPE"
//                      OBJECTS ca identify as other objects.
//                      objects can be treated as objects of common superclass
///       make a parent abstract class
//        public abstract class vehicle {
//          abstract void go();}
///        make a child car class
//        public class Car extends vehicle{
//          @Override
//          void Go()
///       make a child Bike class
//        public class Bike extends vehicle{
//          @Override
//          void Go()
///       in main class
//        Car car = new Car();
//        Bike bike = new Bike();
//        Car[] cars = {car, bike}; // here bike be generate an error call bike can not be a car
//        Vehicle[] vehicle = {car, bike}; // as Vehicle is common in both we use parent class to make string
//



        ////    ##############################
        ////    RUNTIME POLYMORPHISM (DYNAMIC POLYMORPHISM)
        ////    ##############################
//        RUNTIME POLYMORPHISM = when the method that gets executed is decided
//                               at runtime base on the actual type of the object
//        Wood wood; // make abstract parent class
//        System.out.println("Type 1 or 2: ");
//        int choice = scanner.nextInt();
//        if(choice==1){
//            wood = new Pine();
//            wood.Speak();
//        } else if (choice==2) {
//            wood = new HashPine();
//            wood.Speak();
//        }



        ////    ##############################
        ////    Getters and setters method
        ////    ##############################
//        They help protect object data and add rules for accessing or modyfing them
//        GETTERS = Method that make a field READABLE
//        SETTERS = Method that make a field WRITABLE
//          in another class if we write private and in the attributes to not access or change the items
//        to change the private attribute, write in the same class
//        datatype getAttribute(){
//              return this.attribute;
//          this way we can change the private data type
//        in the main write
//        car.getAttribute = "something"
//        setter method to make private attribute writable
//        void setPrice(int price){
//            this.price = price;
        /// in the main
//        car.setPrice(10); // this way we can change the private attribute

///     if you don't want attribute to be writable you can use final keyword
///     private final String Model;



        ////    ##############################
        ////    AGGREGATION = Represents a "has-a" relationship between objects.
        ////    ##############################
//        AGGREGATION = Represents a "has-a" relationship between objects.
//                      one object contains another object as part of its structure,
//                      but the contained objects can exist independently
//        it can use the data of different class
//        Book[] book = {book1, book2}
//        Library library = new Library("NYC", book);



        ////    ##############################
        ////    COMPOSITION = Represents a "part-a" relationship between objects.
        ////    ##############################
//        COMPOSITION = Represents a "part-a" relationship between objects.
//                      for example an Engine is a part of car.
//                      allows complex objects to construct from smaller objects.

        ////    ##############################
        ////    ArrayList
        ////    ##############################
//        import java.util.ArrayList;
//        ArrayList<String> fruits = new ArrayList<>();
//        fruits.add("Apple") // add is a builtin method of ArrayList to add in the list
//        fruits.add("Mango")
//        fruits.add("Orange")
//        fruit.remove(1); // to remove at the index
//        fruits.set(3, "Apple"); // to replace at the index
//        System.out.println(fruits.get(0)); // to get the element at the index
//        System.out.println(fruits.size()); // to know the size af an array
//        Collection.sort(fruit); // first import Collection sort() will sort the list
//


        ////    ##############################
        ////    HASHMAP<k, v>
        ////    ##############################
//        Hashmap = a data structure that stores a key-value pairs
//                  keys are unique, values can be duplicated
//                  doesnot maintains any order, but is memory efficient
//                  HashMap<key, value>
//        HashMap<String, Double> map = new HashMap<>();
//        map.put("apple", 0.5); //to add data use put method using the same key will overwrite the data
//        map.remove("apple"); // to remove
//        System.out.println(map);
//        System.out.println(map.get("apple")); // to get the value of apple
//        System.out.println(map.containsKey("Apple")); // to check the key in the HashMap
//        System.out.println(map.containsValue(0.5)); // to check the value in the HashMap
//        System.out.println(map.size()); // to check the size of the HashMap
//        keySet() is the method to seperate keys from the HashMap




        ////    ##############################
        ////    ENUMS
        ////    ##############################
//        ENUMS = (Enumerations) a special kind of class that
//                represents a fixed set of constants.
//                they improve code readability and are easy to maintain
//                  More efficient with switches when comparing strings.


        ////    ##############################
        ////    THREADING
        ////    ##############################
//        THREADING = allows a program to run multiple tasks simultanously
//                    Helps improve performance with time consuming operations
//                      (File (I/O), network communications, or any background tasks)
//        DemonThread it will end when the main thread is over
//        MyRunnable myRunnable = new MyRunnable();
//        Thread thread = new Thread(myRunnable);
//        thread.setDaemon(true);
//        thread.start();
//        System.out.println("counting 10 second");
//        System.out.println("Enter Name: ");
//        String name = scanner.nextLine().toUpperCase();
//        System.out.println("Hello " + name);











    }
    static void hpb(String name, int age){
        System.out.printf("Happy birthday to you %s\n", name);
        System.out.printf("You are %d years old\n", age);
    }
    static double square(double num){
        return num*num;
    }
    static String full_name(String first, String last) {
        return first + " " + last;
    }

    static double add (double a, double b){
        return a + b;
    }
    static double add (double a, double b, double c){
        return a + b + c;
    }

////    for varargs
    static int add(int... numbers){
        int sum = 0;
        for (int num : numbers){
            sum += num;
        }
        return sum;
    }

}
