abstract class Employee {
    protected String name;
    protected int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateSalary();

    public void displayInfo(){
        System.out.println("ID: "+id +" , Name: "+name+" , Salary: "+calculateSalary());
    }

}
class FullTimeEmployee extends Employee{
    private double monthlySalary;
    private int hoursWorked;

    public FullTimeEmployee(String name, int id, double monthlySalary, int hoursWorked) {
        super(name, id);
        this.monthlySalary = monthlySalary;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
class Intern extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public Intern(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}


