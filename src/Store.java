import java.util.*;

public class Store {

    public static String name;

    Store(String name) {
        this.name = name;

    }
    public String getName() {
        return this.name;
    }

    //Stores the products
    public HashMap<String, Product> products = new LinkedHashMap<>();

    //stores the customers which have purchased the product from the store
    public HashMap<String, Customer> customers = new LinkedHashMap<>();


    public Queue<Order> orders = new LinkedList<>();


    public void addCustomer(Customer customer) {
        if (customers.containsKey(customer.getName())) {
            System.out.println("Customer Already Exists");
        } else {
            customers.put(customer.getName(), customer);

        }

    }


    //add's product to the store, quantity is stored in the Product while creating
    public void addProductToShop(Product product) {

        //it will check if the product is already exist
        if (products.containsKey(product.getProductName())) {
            Product tempProduct = products.get(product.getProductName());
            tempProduct.quantity = tempProduct.quantity + 1;
            products.replace(product.getProductName(), tempProduct);

        } else {
            //if not it will add the product
            products.put(product.getProductName(), product);

        }

    }


    public void removeProduct(Product product, int quantity) {
        String name = product.getProductName();
       //it will check if the product is present in thr products list
        if (products.containsKey(name)) {
            Product storedProduct = products.get(name);

            if (quantity < storedProduct.quantity) {
                storedProduct.quantity -= quantity;
                products.put(name, storedProduct);
            } else {
                // If quantity >= stock, remove the product entirely
                products.remove(name);
            }
        }
    }


    //customer associated to the shop
    public void getAllCustomers() {


        for (Customer customer : customers.values()) {
            System.out.println(customer.getCustomerDetails());

        }

    }


    //gives the product detail
    public void getAllProducts() {
        for (Product product : products.values()) {
            System.out.println("Name of Product : " + product.getProductName() +"\n"+
                    "Quantity of Product : " + product.quantity +"\n"+
                    "Price of Product :" + product.price);

        }
    }

    public void getOrderDetails(){

      orders.forEach(order -> {
          System.out.println("Order Details: \n");
          System.out.println("Customer Name: " + order.customer.getName() + "\n");
          System.out.println("Product details : " + order.product.getProductName() + "\nTotal Purchase Amount : " + order.product.price);
          System.out.println();
      });



    }

}
