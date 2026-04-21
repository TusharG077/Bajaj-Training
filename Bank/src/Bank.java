public class Bank {
    private String bankName;
    private String bankLocation;

    public Bank() {
        System.out.println("Default constructor of Bank class called...");
        this.bankName = "";
        this.bankLocation = "";
    }

    public Bank(String bankName, String bankLocation) {
        System.out.println("Parameterized constructor of Bank class called...");
        this.bankName = bankName;
        this.bankLocation = bankLocation;
    }

    @Override
    public String toString() {
        return "Bank{" +
                "bankName='" + bankName + '\'' +
                ", bankLocation='" + bankLocation + '\'' +
                '}';
    }
}
