public class Car {
    String make = "Ford";
    String model = "Mustang";
    int year = 2005;
    double price= 58000.99;
    boolean isRunning = false;
    String color;

    Car(String model, String color){
        this.model = model;
        this.color = color;
    }

    void drive(){
        System.out.println("You drive a " + this.color + " " + this.model);
    }

    void Start(){
        System.out.println("Starting");
    }
    void stop(){
        System.out.println("Stoping");
    }
}
