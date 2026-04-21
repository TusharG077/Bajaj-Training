import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SBI bank = new SBI("SBI","Pune", 4,
                6,new ArrayList<>(),0);

//            public SBI(String bankName, String bankLocation, int savingBankInterestRate, int FDRatesBasedOnLocation,
//        ArrayList<Customers> listOfCustomers, int currentAccoutInterestRate) {



            Customers c1 = new Customers("Tushar","9898989898",120000);
            Customers c2 = new Customers("Bingo","9898989898",120000);

            bank.addCustomer(c1);
            bank.addCustomer(c2);

            c1.deposit(5000);
            c1.withdraw(3000);

            bank.bookFD(c1,10000, 3);
            bank.displayCustomer();


    }
}