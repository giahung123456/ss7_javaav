package ss7_04;

public class Main {

    public static void main(String[] args) {

        // cấu hình 1
        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailService();

        OrderService service = new OrderService(repo, notify);

        Order order1 = new Order("ORD001");
        service.createOrder(order1);

        System.out.println("----------------");

        // cấu hình 2
        repo = new DatabaseOrderRepository();
        notify = new SMSNotification();

        service = new OrderService(repo, notify);

        Order order2 = new Order("ORD002");
        service.createOrder(order2);

    }
}