import java.util.Arrays;
import java.util.List;

public class LambdaWithStream {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Tushar","Gunjan","Bingo","Gajanan","Anita");

        names.stream().filter(x->x.startsWith("A"))
                .forEach(System.out::println);
    }
}
