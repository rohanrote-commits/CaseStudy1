import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Customer {

    String name;
    String username;
    String email;
    String phone;


    HashSet<Product> purchased = new HashSet<>();
    private Product Product;


    Customer(String name, String username, String email, String phone) {
        this.name = name;
        this.username = username;
        this.email = email;
        this.phone = phone;
    }

    String getName() {
        return name;
    }

    public void purchaseProduct(Store store, Product product) {
        try {
            if (store.products.containsKey(product.getProductName())) {


                boolean flag = true;

                //this method will not work because we cant get product from HashSet without using String
//                boolean flag1 = purchased.contains(product);
//                Product product1 = purchased.stream().filter(x -> x.getProductName().equals(product.getProductName())).findFirst().orElse(null);

                for (Product p1 : purchased) {
                    if (p1.getProductName().equals(product.getProductName())) {
                        p1.quantity += p1.quantity;
                        flag = false;
                        break;
                    }
                }


                if (flag) {
                    Product p = new Product(
                            product.productName,
                            product.price,
                            1
                    );

                    purchased.add(p);

                }

                store.removeProduct(product, 1);

                if (!store.customers.containsKey(this.getName())) {
                    store.addCustomer(this);

                }
            } else {
                throw new ProductNotFoundException("Product Not Found");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


    String getCustomerDetails() {


        StringBuilder builder = new StringBuilder();
        builder.append(getName());
        builder.append("\n");
        builder.append("Total Product's Purchased" + purchased.size());


        purchased.stream()
                .forEach(product -> builder.append("Name of Product is : "
                        + product.getProductName() +
                        "\nTotal Product Purchased"
                        + product.quantity +
                        "\nPrice of the product is " + product.price
                        + "\nTotal amount spent on the Product : "
                        + product.quantity * product.price));

        return builder.toString();
    }


}











