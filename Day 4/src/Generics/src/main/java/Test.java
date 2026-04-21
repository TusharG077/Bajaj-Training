public class Test {
    public static void main(String[] args) {
        Box<String> box = new Box();
        box.set("Tushar");
        System.out.println(box.get());
    }
}
