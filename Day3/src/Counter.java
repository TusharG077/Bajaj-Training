class StaticCounterEx {
    private static int counter=0;
    private String name;
    private int age;

    public StaticCounterEx(){
        counter+=1;
        name="Tushar";
        age=22;
    }
    public static void count(){
        System.out.println("Counter :"+counter);
    }
}
public class Counter{
    public static void main(String[] args) {
        StaticCounterEx s1 = new StaticCounterEx();
        StaticCounterEx s2 = new StaticCounterEx();
        StaticCounterEx s3 = new StaticCounterEx();
        StaticCounterEx s4 = new StaticCounterEx();

        StaticCounterEx.count();
    }
}
