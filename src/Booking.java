public class Booking {

    String customerName;
    String phone;
    int roomNo;
    String category;
    double amount;

    public Booking(String customerName, String phone,
                   int roomNo, String category, double amount) {

        this.customerName = customerName;
        this.phone = phone;
        this.roomNo = roomNo;
        this.category = category;
        this.amount = amount;
    }
}