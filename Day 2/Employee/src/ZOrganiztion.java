import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ZOrganiztion {
    public static void main(String[] args) {

        Project p1 = new Project("Economer app","ForUs",["java","Angular","MYSQL"],
        new ArrayList<Employee> = {new WageEmployee(101,"Tushar",10000,200,"Dec")});



//        ArrayList<Employee> empList = new ArrayList<Employee>();
//        char ch;
//        Scanner input = new Scanner(System.in);
//
//        do {
//            System.out.print("1] Add employee \n2] Employee List \n3] Search Employee \n4] Delete Employee \nEnter your choice : ");
//            int choice = input.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Enter empId : ");
//                    int id = input.nextInt();
//                    System.out.print("Enter name : ");
//                    String name = input.next();
//                    System.out.print("Enter basicSalary : ");
//                    double sal = input.nextDouble();
//
//                    empList.add(new Employee(id, name, sal));
//                    System.out.println("Employee added succesfully...");
//                    break;
//
//                case 2:
//                    System.out.println("Employee Details: ");
//                    for(Employee emp : empList){
//                        System.out.println(emp);
//                    }
//                    break;
//
//                case 3:
//                    System.out.print("Enter the Id of employee to search : ");
//                    boolean found = false;
//                    int enteredId= input.nextInt();
//                    for(Employee e : empList){
//                        if(e.empId==enteredId){
//                            e.toString();
//                            found=true;
//                        }
//                    }
//                    if(!found){
//                        System.out.println("Not Found..");
//                    }
//                    break;
//
//                case 4:
//                    System.out.print("Enter the Id of employee which you want to delete: ");
//                    enteredId= input.nextInt();
//                    if(empList.contains(enteredId)){
//                        empList.remove(enteredId);
//                    }
//                    break;
//
//                case 5:
//                    for(Employee emp : empList){
//                        if(emp.basicSalary < 30000){
//                            double bonus = (emp.basicSalary * 10)/100;
//                            emp.basicSalary+=bonus;
//                        }
//                    }
//                    System.out.println("Salary Updated Successfully...");
//                    break;
//
//                case 6:
//                    Collections.sort(empList, Comparator.comparing(Employee::getName));
//                    for(Employee e : empList){
//                        System.out.println(e.toString() );
//                    }
//                    break;
//
//                default:
//                    System.out.println("Invalid choice...");
//            }
//            System.out.println();
//            System.out.print("Do you want to continue? :");
//            ch=input.next().charAt(0);
//        }while(ch=='y' || ch=='Y');
    }
}