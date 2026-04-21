class Player{
        static String league = "IPL";
        String name;


        Player(String name){
            this.name=name;
        }
}

public class StaticEx {
    static int num;
    static{
        num =100;
        System.out.println("calling static method before main method...");
    }
    public static void main(String[] args) {
        System.out.println("The main method is called...");
        Player p = new Player("MS Dhoni");
        System.out.println(num);

    }
}
