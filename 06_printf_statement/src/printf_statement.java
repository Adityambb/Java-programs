public class printf_statement {
    public static void main(String[] args){
        // printf () = is used to format output
        // %[flags][width][.precision][specifier-character]

//        String name = "John Wick";
//        char first_name = 'J';
//        int age = 30;
//        double height = 60.5;
//        boolean isEmployed = true;
//
//        System.out.printf("Hello %s\n", name);
//        System.out.printf("Your first name is %c\n", first_name);
//        System.out.printf("Your age is %d years old\n", age);
//        System.out.printf("Your height is %.1f inches tall\n", height);
//        System.out.printf("Are you employed: %b\n", isEmployed);
//
//        System.out.printf("%s is %d years old\n", name, age);

        // %[flags][width][.precision][specifier-character]
        // [.precision]
        double price1 = 9.9999;
        double price2 = 100.5;
        double price3 = -54.01;

        System.out.printf("%.1f\n", price1);
        System.out.printf("%.2f\n", price2);
        System.out.printf("%.3f\n", price3);

        String name = "Bro code";
        int length = name.length();

        char letter = name.charAt(1);
        int index = name.indexOf("o");
        int lastIndex = name.lastIndexOf("o");

//        name = name.toLowerCase();
//        name = name.toUpperCase();
//        name = name.trim();
        name = name.replace("o", "a");

//        name.isEmpty(); // isEmpty is used to check
        if(name.contains("")){
            System.out.println("hdb");
        }else {
            System.out.println("djh");
        }

        if(name.equalsIgnoreCase("password")){
            System.out.println("hgh");
        }
        System.out.println(name);
    }
}
