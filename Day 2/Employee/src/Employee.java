public class Employee {
    int empId;
    String name;
    double basicSalary;

    public Employee(){
        System.out.println("Default constructor is called..");
    }
    public Employee(int empId, String name, double basicSalary){
        System.out.println("Parameterized constructor is called..");
        this.empId=empId;
        this.name=name;
        this.basicSalary=basicSalary;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    @Override
    public String toString() {
        return "Employee{" + " empId=" + empId + ", name='" + name + '\'' + ", basicSalary= " + basicSalary + '}';
    }
}
