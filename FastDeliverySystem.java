/**
 * HỆ THỐNG TÍNH CƯỚC FASTDELIVERY (LEGACY CODE)
 * Vấn đề: Dùng Overloading sai mục đích, gây lỗi Static Binding.
 */

abstract class Order {
    protected String id;
    public Order(String id) { 
        this.id = id; 
    }
    public double calculate() { 
        return 15000;
    }
    public void addVoucher(String code) {
        System.out.println("Áp dụng voucher: " + code);
    }
    public void addVoucher(String code, double extraDiscount) {
        System.out.println("Áp dụng voucher: " + code
                            + " | Giảm thêm: " + extraDiscount + "đ");
    }
    public abstract double calculateFee();
}
class ExpressOrder extends Order {
    public ExpressOrder(String id) { 
        super(id); 
    }
    @Override
    public double calculateFee() {
        return 30000;
    }
}
class StandardOrder extends Order {
    public StandardOrder(String id) {
        super(id);
    }
    @Override
    public double calculateFee() {
        return 15000;
    }
}
public class FastDeliverySystem {
    public static void main(String[] args) {
        Order[] orders = {
            new StandardOrder("STD_01"),
            new ExpressOrder("EXP_01"),
            new StandardOrder("STD_02"),
            new ExpressOrder("EXP_02")
        };
        System.out.println("Danh sách cước phí");
        for (Order order : orders) {
            System.out.println(order.id + " : " + order.calculateFee() + "đ");
        }
        System.out.println("Kiểm tra Overloadding");
        orders[0].addVoucher("SALE10");
        orders[1].addVoucher("VIP20", 5000);
        System.out.println("\n===== DYNAMIC BINDING =====");
        Order o2 = new ExpressOrder("EXP_03");
        System.out.println("Kiểu tham chiếu Order");
        System.out.println("Đối tượng thực tế ExpressOrder");
        System.out.println("Cước phí: " + o2.calculateFee() + "đ");
        o2.addVoucher("SALE10");
        o2.addVoucher("VIP20", 5000);
    }
}                                                                                                       