public class Friends {
    String name;
    static int NumOfFriends; // using static keyword make the all methods have access to it

    Friends(String name){
        this.name = name;
        NumOfFriends++;
    }

    static void totalNum(){
        System.out.println("You have " + NumOfFriends + " of friends");
    }
}
