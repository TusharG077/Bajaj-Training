import java.util.ArrayList;

public class SBI extends Bank{
    private int savingBankInterestRate;
    private int FDRatesBasedOnLocation;
    private int currentAccoutInterestRate;
    private ArrayList<Customers> listOfCustomers;

    public SBI(String bankName, String bankLocation, int savingBankInterestRate, int FDRatesBasedOnLocation, ArrayList<Customers> listOfCustomers, int currentAccoutInterestRate) {
        super(bankName, bankLocation);
        this.savingBankInterestRate = savingBankInterestRate;
        this.FDRatesBasedOnLocation = FDRatesBasedOnLocation;
        this.listOfCustomers = listOfCustomers;
        this.currentAccoutInterestRate = currentAccoutInterestRate;
    }

    public void addCustomer(Customers c){
        if(listOfCustomers==null){
            listOfCustomers=new ArrayList<>();
        }
        listOfCustomers.add(c);
    }

    public void displayCustomer(){
        for(Customers cust : listOfCustomers){
            cust.toString();
        }
    }

    public double calculateRateOfInterestforFD(int years){
        if (years < 1) return 5.0;
        else if (years <=5 ) return 6.5;
        else return 8.0;
    }

    public void bookFD(Customers c, double amount, int years){
        double rate =calculateRateOfInterestforFD(years);
        double interest = (amount * rate * years)/100;

        System.out.println("FD Booked for :"+c.getCustName());
        System.out.println("Interst Earned : "+interest);
    }
}

