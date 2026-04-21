import java.util.HashMap;
import java.util.*;



public class LambdaWithMap {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1,"Tushar");
        map.put(2,"Gunjan");
        map.put(3,"Bingo");
        map.put(4,"Anita");
        map.put(5,"Gajanan");

//        map.forEach((key,value)->System.out.println("Id: "+key+", Name: "+value));
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            int key = entry.getKey();
            String value =  entry.getValue();

            System.out.println("Id: "+key+", Name: "+value);
        };
    }
}
