public class Product {

    String productName;
    Integer price;
    Integer quantity;


    Product(String productName, Integer price, Integer quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;

    }

    public void addProduct() {
        this.quantity = this.quantity + 1;

    }


    public String getProductName() {
        return this.productName;
    }

    public Integer getPrice() {
        return this.price;

    }

}
