//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Tushar",101,75000, 8);
        Employee emp2 = new Intern("Gunjan",102,5000,8);
        Employee emp3 = new FullTimeEmployee("Bingo",104,80000, 8);


        emp1.displayInfo();
        emp2.displayInfo();
    }
}