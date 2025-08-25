import javax.swing.text.html.Option;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.Scanner;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    private static final Pattern emailPattern =
            Pattern.compile("^(?!.*\\.{2})[a-z][a-z0-9.]{2,20}@[a-z]{3,20}\\.[a-z]{2,3}$");
    private static final Pattern userNamePattern =
            Pattern.compile("^(?!.*[._]{2})(?![._])[a-zA-Z][a-zA-Z0-9._]{4,18}[a-zA-Z0-9]$"); //
    private static final Pattern phoneNumberPattern =
            Pattern.compile("^[6-9][0-9]{9,10}$");
    static LinkedHashMap<String, Store> stores = new LinkedHashMap<>();
    static HashMap<Customer, Customer> customers = new LinkedHashMap<>();

    public static void operationsAsStoreManager(Store store) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of operation you want to perform :" +
                "\n1 for Adding product to shop " +
                "\n2 for removing product from store" +
                "\n3 for fetching the customer details" +
                "\n4 for fetching the product details " +
                "\n5 for Order details");
        int option = input.nextInt();

        switch (option) {
            case 1:
                System.out.print("Enter the product name : ");
                String productName = input.next();
                System.out.print("Enter the product price : ");
                Integer productPrice = input.nextInt();
                System.out.print("Enter the product quantity : ");
                Integer productQuantity = input.nextInt();

                if (store.products.containsKey(productName)) {
                    Product product = store.products.get(productName);
                    product.quantity = productQuantity;
                    store.addProductToShop(product);

                } else {
                    Product product = new Product(
                            productName,
                            productPrice,
                            productQuantity
                    );

                    store.addProductToShop(product);
                }
                break;
            case 2:
                System.out.println("Enter the product name : ");
                String name = input.next();
                try {
                    if (store.products.containsKey(name)) {
                        System.out.println("Enter the quantity to be removed :");
                        Integer quantity = input.nextInt();

                        Product product1 = store.products.get(name);
                        store.removeProduct(product1, quantity);
                    } else {
                        throw new ProductNotFoundException("Product not found");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case 3:
                System.out.println("Choose wether to get details of single customer or All the customers :" +
                        "\n1 for single customer" +
                        "\n2 for all the customers");

                Integer option1 = input.nextInt();
                switch (option1) {
                    case 1:
                        System.out.println("Enter the customer name : ");
                        String customerName = input.next();
                        try {
                            if (store.customers.containsKey(customerName)) {
                                Customer customer = store.customers.get(customerName);
                                customer.getCustomerDetails();
                            } else {
                                throw new CustomerNotFoundException("Customer named : " + customerName + "does not exist");
                            }
                        } catch (CustomerNotFoundException e) {
                            e.getMessage();
                        }
                        break;
                    case 2:
                        store.getAllCustomers();
                }
                break;
            case 4:
                store.getAllProducts();

                break;
            case 5:
                //to get orders in the store
                System.out.println("Order details for store : " + store.getName());
                store.getOrderDetails();
                break;
            default:
                System.out.println("Invalid input");


        }


    }


    public static void main(String[] args) {
        boolean repetativeSwitch = true;
        do {
            Scanner sc = new Scanner(System.in);

            System.out.println("Welcome to the Store Management System");

            System.out.println("Specify for which role you are here");

            String role = sc.nextLine();

            switch (role) {
                case "StoreManager":
                    System.out.println("Enter the name of the Store :");

                    String storeName = sc.nextLine();

                    Optional<Store> storeToOperate = Optional.ofNullable(stores.get(storeName));

                    storeToOperate.ifPresentOrElse(Main::operationsAsStoreManager,
                            () -> {
                                try {
                                    throw new StoreNotFoundException("Store Not Found");
                                } catch (StoreNotFoundException e) {
                                    System.out.println(e.getMessage());
                                    ;
                                }
                            });


                    //Old code
//                    try {
//                        if (stores.containsKey(storeName)) {
//                            Store store = stores.get(storeName);
//                            operationsAsStoreManager(store);
//                        } else {
//                            throw new StoreNotFoundException("Store named : " + storeName + " does not exist");
//                        }
//
//                    } catch (StoreNotFoundException e) {
//                        System.out.println(e.getMessage());
//
//                    }
                    break;
                case "Admin":
                    System.out.println("Choose the operation you want to perform :");
                    System.out.println("1 for adding store");
                    System.out.println("2 for getting all the store");
                    switch (sc.nextLine()) {
                        case "1":

                            System.out.println("Enter the name of the Store :");


                            String name = sc.nextLine();


                            Optional<Store> storeToAdd = Optional.ofNullable(stores.get(name));

                            storeToAdd.ifPresentOrElse(s -> {
                                try {
                                    throw new Exception("Store Already Exist");
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }, () -> {
                                stores.put(name, new Store(name));
                            });


//                                if (stores.containsKey(name)) {
//                                    throw new Exception("Store Already Exist");
//                                } else {
//
//                                    Store store1 = new Store(name);
//                                    stores.put(name, store1);
//                                }


                        case "2":


                            //old code
                            try {


                                if (!stores.isEmpty()) {
                                    stores.values().
                                            forEach(store -> System.out.println(store.getName()));

                                } else {
                                    throw new Exception("No Store Exist");

                                }
                            } catch (Exception e) {
                                e.getMessage();
                                e.printStackTrace();
                            }


                    }

                    break;
                case "Customer":
                    try {


                        System.out.println("Enter the name of the customer :");
                        String customerName = sc.nextLine();

                        //validating username
                        System.out.println("Enter the  username : ");
                        String username = sc.nextLine();

                        if (!userNamePattern.matcher(username).matches()) {
                            throw new Exception("invalid username");
                        }

                        //validating email
                        System.out.println("Enter the  email : ");
                        String email = sc.nextLine();
                        if (!emailPattern.matcher(email).matches()) {
                            throw new Exception("Invalid email");
                        }

                        //validating phone number
                        System.out.println("Enter the  mobile number : ");
                        String mobileNumber = sc.nextLine();
                        if (!phoneNumberPattern.matcher(mobileNumber).matches()) {
                            throw new Exception("Invalid mobile number");

                        }


                        System.out.println("Enter the name of Shop from where you want to purchase the product :");
                        String shopName = sc.nextLine();
                        try {
                            Optional<Store> storeToPurchase = Optional.ofNullable(stores.get(shopName));

                            if (storeToPurchase.isPresent()) {

                                Store store = storeToPurchase.get();

                                Optional<HashMap<String, Customer>> customerOfStore = Optional.ofNullable(store.customers);
                                if (customerOfStore.isPresent()) {


                                    Optional<Customer> customer = Optional.ofNullable(customerOfStore.get().get(customerName));
                                    customer.ifPresentOrElse(c ->
                                    {
                                        System.out.println("Enter the product name : ");
                                        String productName = sc.nextLine();
                                        Optional<HashMap<String, Product>> productsOptionals = Optional.ofNullable(store.products);
                                        if (productsOptionals.isPresent()) {
                                            Optional<Product> product = Optional.ofNullable(productsOptionals.get().get(productName));


                                            if (product.isPresent()) {
                                                c.purchaseProduct(store, product.get());
                                                Order o = new Order(c, product.get(), "Product Purchased");
                                                o.orderId = o.baseId + 1;
                                                o.baseId = o.baseId + 1;
                                                store.orders.add(o);

                                            } else {
                                                try {
                                                    throw new ProductNotFoundException("Product not found in the store");
                                                } catch (ProductNotFoundException e) {
                                                    throw new RuntimeException(e);
                                                }

                                            }


                                        }

                                    }, () -> {
                                        Customer customer1 = new Customer(customerName, username, email, mobileNumber);
                                        System.out.println("Enter the product name : ");
                                        String productName = sc.nextLine();

                                        Optional<Product> product = Optional.ofNullable(store.products.get(productName));
                                        if (product.isPresent()) {
                                            customer1.purchaseProduct(store, product.get());
                                            Order o = new Order(customer1, product.get(), "Product Purchased");
                                            store.orders.add(o);
                                        } else {
                                            try {
                                                throw new ProductNotFoundException("Product is not Present in Store");
                                            } catch (ProductNotFoundException e) {
                                                throw new RuntimeException(e);
                                            }
                                        }


                                    });
                                }


//                                if (!store.customers.isEmpty() && store.customers.containsKey(customerName)) {
//                                    //*
//                                    Customer customer = store.customers.get(customerName);
//                                    System.out.println("Enter the product name : ");
//                                    String productName = sc.nextLine();
//
//
//                                    try {
//                                        if (store.products.containsKey(productName)) {
//                                            Product product = store.products.get(productName);
//                                            customer.purchaseProduct(store, product);
//                                            Order o = new Order(customer, product, "Product Purchased");
//                                            o.orderId = o.baseId + 1;
//                                            o.baseId = o.baseId + 1;
//
//                                            store.orders.add(o);
//                                        } else {
//                                            throw new ProductNotFoundException("Product not found");
//                                        }
//                                    } catch (ProductNotFoundException e) {
//                                        e.getMessage();
//                                        e.printStackTrace();
//                                    }
//
//
//                                } else {
//                                    Customer customer = new Customer(customerName, username, email, mobileNumber);
//                                    System.out.println("Enter the product name : ");
//                                    String productName = sc.nextLine();
//                                    Product product = store.products.get(productName);
//                                    customer.purchaseProduct(store, product);
//                                    Order o = new Order(customer, product, "Product Purchased");
//                                    store.orders.add(o);
//                                }
                            } else {
                                throw new StoreNotFoundException("Store not found");
                            }
                        } catch (StoreNotFoundException e) {
                            System.out.println(e.getMessage());
                            e.printStackTrace();


                        }
                    } catch (Exception e) {
                        e.getMessage();
                        e.printStackTrace();
                    }
                    break;
                case "Exit":
                    System.out.println("Goodbye");
                    repetativeSwitch = false;
                    break;
                default:
                    System.out.println("Invalid input");


            }
        } while (repetativeSwitch);
    }

}

