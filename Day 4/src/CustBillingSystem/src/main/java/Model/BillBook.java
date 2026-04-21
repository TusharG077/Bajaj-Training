package Model;

import java.util.Date;

public class BillBook extends Customer{
    private int billId;
    private Date billDate;
    private String productName;
    private int quantity;
    private double totalAmount;

    public BillBook(int custId, String name, String mobile, String address, int billId, Date billDate, String productName, int quantity, double totalAmount) {
        super(custId, name, mobile, address);
        this.billId = billId;
        this.billDate = billDate;
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
    }
}
