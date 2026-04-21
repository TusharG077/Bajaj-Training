class Complex{
    private int id;
    private int age;

    public Complex(){
        System.out.println("Deafult constructor is called..");
        id=0;
        age=0;
    }
    public Complex(int id,int name){
        System.out.println("Parameterized constructor is called..");
        this.id=0;
        this.age=0;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Complex{" +
                "id=" + id +
                ", age=" + age +
                '}';
    }
}