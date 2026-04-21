interface MyFunctInterface {
    void sayHello();
}


class LambdaWithFunctInterface{
    public static void main(String[] args) {
        MyFunctInterface obj = ()-> System.out.println("Hello");
        obj.sayHello();
    }
}
