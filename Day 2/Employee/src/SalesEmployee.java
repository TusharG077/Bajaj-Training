public class SalesEmployee extends Employee{

    private int sales;
    private double commision;
    private double netSalary;

    public SalesEmployee(){
        super();
        System.out.println("Default constructor is called...");
        this.sales=0;
        this.commision=0;
        this.netSalary=0;
    }

    public SalesEmployee(int sales, int empId, String name, double basicSalary){
        super();
        System.out.println("Parameterized constructor is called...");
        this.sales=sales;
        this.commision=0;
        this.netSalary=0;
    }

    @Override
    public String toString() {
        return super.toString()+
                "sales=" + sales +
                ", commision=" + commision +
                ", netSalary=" + netSalary;
    }

    public void calculateSalary(){
        if(sales<5000){
            this.commision=0.05*super.getBasicSalary();
        } else if (sales>=5000 && sales<10000) {
            this.commision=0.10*super.getBasicSalary();
        } else if (sales>=10000 && sales<15000) {
            this.commision=0.15*super.getBasicSalary();
        } else if (sales>=15000 && sales<50000) {
            this.commision=0.25*super.getBasicSalary();
        } else if (sales>=50000) {
            this.commision=0.50*super.getBasicSalary();
        }else {
            System.out.println("Commision is not applicable to you...");
        }

        this.netSalary=super.getBasicSalary()+this.commision;
    }
}
