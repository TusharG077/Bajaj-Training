package Model;

public class Customer {
    private int custId;
    private String name;
    private String mobile;
    private String address;

    public Customer(int custId, String name, String mobile, String address) {
        this.custId = custId;
        this.name = name;
        this.mobile = mobile;
        this.address = address;
    }
}
