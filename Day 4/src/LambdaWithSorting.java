import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class LambdaWithSorting {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5,2,3,5);
        Collections.sort(list,(a,b)->a-b);
        System.out.println(list);
    }
}
