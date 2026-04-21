import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsApi {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        List<Integer> result = list.stream()
                .filter(x->x%2==0)
                .collect(Collectors.toList());

        System.out.println(result);

    }
}
