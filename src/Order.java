public class Order {
    static  int baseId = 100;
    Integer orderId;
    Customer customer;
    Product product;
    String Status;
    public Order(Customer customer, Product product, String Status) {
        this.customer = customer;
        this.product = product;
        this.Status = Status;
    }

    public Order(Customer customer, Product product) {
        this.customer = customer;
        this.product = product;

    }







}
