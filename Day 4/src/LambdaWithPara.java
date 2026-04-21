public interface LambdaWithPara {
    int add(int a, int b);
}
class Test{
    public static void main(String[] args) {
        LambdaWithPara x = (a,b)->{
            int result = a+b;
            return result;
        };
        System.out.println(x.add(10,20));
    }
}