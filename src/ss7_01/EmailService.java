package ss7_01;
public class EmailService {

    public void sendEmail(Customer customer, Order order) {
        System.out.println("Đã gửi email đến " + customer.getEmail() +
                ": Đơn hàng " + order.getId() + " đã được tạo");
    }
}