import java.util.Scanner;

public class WageEmployee extends Employee{
    double wages;
    int numberOfHours;

    public WageEmployee(){
        super();
        System.out.println("Default Constructor is called...");
        this.numberOfHours=0;
        this.wages=0;
    }
    public WageEmployee(int empId, String name, double basicSalary,int numberOfHours,String monthName){
        super();
        System.out.println("Parameterized Constructor of Wage Employee is called...");
        this.numberOfHours=0;
        this.wages=0;
    }

    public void calculateSalary(){
        double perDaySalary;
        double perHourSalary;
        int noOfDaysInMonth;

        noOfDaysInMonth=31;
        perDaySalary=super.getBasicSalary()/noOfDaysInMonth;

        perHourSalary=perDaySalary/8;

    }

    @Override
    public String toString() {
        return "WageEmployee{" +
                "month='" + month + '\'' +
                ", numberOfHours=" + numberOfHours +
                '}';
    }


    Scanner input = new Scanner(System.in);
    int choosenMonth = input.nextInt();



}
