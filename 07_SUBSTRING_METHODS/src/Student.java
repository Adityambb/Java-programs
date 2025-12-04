public class Student {

    String name;
    int age;
    double gpa;
    boolean is_Enrolled;

    Student (String name, int age, double gpa){
        this.name = name; // this reffers to the keyword that is currently constructing
        this.age = age;
        this.gpa = gpa;
    }
    void study(){
        System.out.println(this.name + " is studying");
    }
}
