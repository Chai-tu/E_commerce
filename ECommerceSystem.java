import java.util.*;
import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

class Product {
    private int productId;
    private String productName;
    private double productPrice;
    private int productAvailability;
    private int category;
    private int quantity;
    private String description;

    Product(int productId, String productName, double productPrice, int productAvailability, int category, String description) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productAvailability = productAvailability;
        this.category = category;
        this.quantity = 0;
        this.description = description;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public int getProductAvailability() {
        return productAvailability;
    }

    public int getCategory() {
        return category;
    }

    public int getQuantity() {
        return this.quantity;
    }
    
    public String getDescription() {
        return description;
    }

    public String getCategoryName() {
        switch (category) {
            case 1:
                return "Men's Clothing";
            case 2:
                return "Men's Footwear & Accessories";
            case 3:
                return "Women's Clothing";
            case 4:
                return "Women's Footwear & Accessories";
            case 5:
                return "Boy Kid";
            case 6:
                return "Girl Kid";
            case 7:
                return "Appliances";
            case 8:
                return "Electronics";
            case 9:
                return "Food & Beverages";
            default:
                return "No service";
        }
    }

    public void incrementQuantity() {
        this.quantity += 1;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void reduceAvailability(int quantity) {
        this.productAvailability -= quantity;
    }
}

class Customer {
    private String name;
    private int age;
    private String emailId;
    private String address;
    private long phoneNumber;
    private long pinCode;
    private String placeName;
    private String password;

    Customer(String name, int age, String emailId, String address, long phoneNumber, long pinCode, String placeName, String password) {
        this.name = name;
        this.age = age;
        this.emailId = emailId;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.pinCode = pinCode;
        this.placeName = placeName;
        this.password = password;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public String getEmailId() {
        return this.emailId;
    }

    public String getAddress() {
        return this.address;
    }

    public long getPhoneNumber() {
        return this.phoneNumber;
    }

    public long getPinCode() {
        return this.pinCode;
    }
    
    public String getPassword() {
        return this.password;
    }

    public String getPlaceName() {
        switch ((int) this.pinCode) {
            case 502329:
                return "Sangareddy";
            case 500085:
                return "Jntu Kukatpally";
            case 500062:
                return "ECIL";
            case 500039:
                return "Boduppal";
            case 500034:
                return "Banjara Hills";
            case 500081:
                return "Madhapur";
            case 500006:
                return "Dhoolpet";
            case 500080:
                return "Gandhinagar";
            default:
                return "No service";
        }
    }
}

class User {
    private String username;
    private String password;
    private Customer customer;

    public User(String username, String password, Customer customer) {
        this.username = username;
        this.password = password;
        this.customer = customer;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Customer getCustomer() {
        return customer;
    }
}

class UserManager {
    private static final String USER_FILE = "users.txt";
    private List<User> users;
    
    public UserManager() {
        users = new ArrayList<>();
        loadUsers();
    }
    
    public boolean registerUser(User newUser) {
        // Check if username already exists
        for (User user : users) {
            if (user.getUsername().equals(newUser.getUsername())) {
                return false;
            }
        }
        
        users.add(newUser);
        saveUsers();
        return true;
    }
    
    public User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    private void loadUsers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 8) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    String email = parts[2];
                    String address = parts[3];
                    long phone = Long.parseLong(parts[4]);
                    long pincode = Long.parseLong(parts[5]);
                    String place = parts[6];
                    String password = parts[7];
                    
                    Customer customer = new Customer(name, age, email, address, phone, pincode, place, password);
                    User user = new User(phone + "", password, customer);
                    users.add(user);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, that's okay
        }
    }
    
    private void saveUsers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USER_FILE))) {
            for (User user : users) {
                Customer customer = user.getCustomer();
                writer.println(customer.getName() + "," + customer.getAge() + "," + 
                              customer.getEmailId() + "," + customer.getAddress() + "," +
                              customer.getPhoneNumber() + "," + customer.getPinCode() + "," +
                              customer.getPlaceName() + "," + customer.getPassword());
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }
}

class ShoppingCart {
    private List<Product> items;
    private int quantity;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public List<Product> getItems() {
        return items;
    }

    public void addToCart(Product product, int quantity) {
        // Check if product already exists in cart
        boolean found = false;
        for (Product p : items) {
            if (p.getProductId() == product.getProductId()) {
                p.setQuantity(p.getQuantity() + quantity);
                found = true;
                break;
            }
        }
        
        if (!found) {
            Product newProduct = new Product(
                product.getProductId(), 
                product.getProductName(), 
                product.getProductPrice(), 
                product.getProductAvailability(), 
                product.getCategory(),
                product.getDescription()
            );
            newProduct.setQuantity(quantity);
            this.items.add(newProduct);
        }
        
        this.quantity += quantity;
    }
    
    public void removeFromCart(int productId, int quantity) {
        Iterator<Product> iterator = items.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductId() == productId) {
                if (product.getQuantity() <= quantity) {
                    iterator.remove();
                    this.quantity -= product.getQuantity();
                } else {
                    product.setQuantity(product.getQuantity() - quantity);
                    this.quantity -= quantity;
                }
                break;
            }
        }
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        
        System.out.println("Shopping Cart:");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-25s | %-12s | %-15s | %-15s |\n", "Product ID", "Name", "Price (₹)", "Quantity", "Total (₹)");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");

        double cartTotal = 0;
        for (Product product : this.items) {
            double productTotal = product.getProductPrice() * product.getQuantity();
            cartTotal += productTotal;
            System.out.printf("| %-15s | %-25s | ₹%-11.2f | %-15s | ₹%-14.2f |\n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getProductPrice(),
                    product.getQuantity(),
                    productTotal);
        }

        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-70s | %-15s | ₹%-14.2f |\n", "Cart Total", "", cartTotal);
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
    }

    public void processOrder(Customer customer) {
        double total = calculateTotalPrice();
        System.out.println("Order processed for customer " + customer.getName());
        applyDiscounts(total);
    }

    public double calculateTotalPrice() {
        double total = 0.0;
        for (Product product : this.items) {
            total += product.getProductPrice() * product.getQuantity();
        }
        return total;
    }

    private void applyDiscounts(double total) {
        double discountPercentage = 0;
        
        if (total > 5000) {
            discountPercentage = 0.25;
        } else if (total > 2500) {
            discountPercentage = 0.10;
        } else if (total > 1500) {
            discountPercentage = 0.05;
        }
        
        double discountAmount = total * discountPercentage;
        double discountedTotal = total - discountAmount;

        System.out.println("\nPrice : ₹" + total);
        if (discountAmount > 0) {
            System.out.println("Discount (" + (discountPercentage * 100) + "%) : ₹" + discountAmount);
        }
        System.out.println("\nTotal Amount : ₹" + discountedTotal);
    }
    
    public void clearCart() {
        this.items.clear();
        this.quantity = 0;
    }
}

class Order {
    private String orderId;
    private Date orderDate;
    private List<Product> items;
    private double totalAmount;
    private String status;
    private Customer customer;
    
    public Order(String orderId, List<Product> items, double totalAmount, Customer customer) {
        this.orderId = orderId;
        this.orderDate = new Date();
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.status = "CONFIRMED";
        this.customer = customer;
    }
    
    public String getOrderId() { return orderId; }
    public Date getOrderDate() { return orderDate; }
    public List<Product> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public Customer getCustomer() { return customer; }
    
    public void setStatus(String status) { this.status = status; }
    
    public void displayOrder() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, HH:mm");
        
        System.out.println("\nOrder Details:");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + sdf.format(orderDate));
        System.out.println("Status: " + status);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Delivery to: " + customer.getAddress() + ", " + customer.getPlaceName());
        
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-25s | %-12s | %-15s | %-15s |\n", "Product ID", "Name", "Price (₹)", "Quantity", "Total (₹)");
        System.out.println("------------------------------------------------------------------------------------------------------------------------");

        for (Product product : this.items) {
            double productTotal = product.getProductPrice() * product.getQuantity();
            System.out.printf("| %-15s | %-25s | ₹%-11.2f | %-15s | ₹%-14.2f |\n",
                    product.getProductId(),
                    product.getProductName(),
                    product.getProductPrice(),
                    product.getQuantity(),
                    productTotal);
        }

        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %-70s | %-15s | ₹%-14.2f |\n", "Order Total", "", totalAmount);
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
    }
}

class OrderManager {
    private List<Order> orders;
    
    public OrderManager() {
        this.orders = new ArrayList<>();
    }
    
    public void addOrder(Order order) {
        orders.add(order);
    }
    
    public List<Order> getCustomerOrders(Customer customer) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomer().getPhoneNumber() == customer.getPhoneNumber()) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }
}

public class ECommerceSystem {
    private static UserManager userManager = new UserManager();
    private static OrderManager orderManager = new OrderManager();
    private static Customer currentCustomer = null;
    private static ShoppingCart cart = new ShoppingCart();
    private static Scanner sc = new Scanner(System.in);
    
    // Product database
    private static Map<Integer, Product> allProducts = new HashMap<>();
    
    public static void main(String[] args) {
        initializeProducts();
        
        System.out.println("==========================================");
        System.out.println("      WELCOME TO E-COMMERCE SYSTEM       ");
        System.out.println("==========================================");
        
        boolean exit = false;
        while (!exit) {
            if (currentCustomer == null) {
                showAuthMenu();
            } else {
                showMainMenu();
            }
        }
        
        System.out.println("Thank you for using our E-Commerce System!");
        sc.close();
    }
    
    private static void initializeProducts() {
        // Men's Clothing
        allProducts.put(101, new Product(101, "Casual Shirts", 499.45, 100, 1, "Comfortable casual shirts for men"));
        allProducts.put(102, new Product(102, "T-Shirts", 599.45, 50, 1, "Cotton t-shirts for daily wear"));
        allProducts.put(103, new Product(103, "Jeans & Trousers", 999, 60, 1, "Denim jeans and formal trousers"));
        allProducts.put(104, new Product(104, "Ethnic wear", 799, 78, 1, "Traditional ethnic wear for men"));
        allProducts.put(105, new Product(105, "Shorts", 399, 47, 1, "Comfortable shorts for summer"));
        allProducts.put(106, new Product(106, "Formal Wear", 1099, 20, 1, "Professional formal wear"));
        
        // Men's Footwear & Accessories
        allProducts.put(201, new Product(201, "Sports Shoes", 599, 78, 2, "Comfortable sports shoes"));
        allProducts.put(202, new Product(202, "Walking Shoes", 499, 48, 2, "Shoes for walking and casual wear"));
        allProducts.put(203, new Product(203, "Sneakers", 1199, 96, 2, "Trendy sneakers"));
        allProducts.put(204, new Product(204, "Sandals", 499, 97, 2, "Comfortable sandals"));
        allProducts.put(205, new Product(205, "Formal Shoes", 799, 21, 2, "Leather formal shoes"));
        allProducts.put(206, new Product(206, "Casual Shoes", 999, 54, 2, "Casual wear shoes"));
        allProducts.put(207, new Product(207, "Smart Watches", 2599, 74, 2, "Smart watches with multiple features"));
        
        // Add other categories similarly...
        // For brevity, I'm adding a few products from each category
        
        // Women's Clothing
        allProducts.put(301, new Product(301, "Kurtas & Sets", 899, 45, 3, "Traditional kurtas and sets"));
        allProducts.put(302, new Product(302, "Sarees", 2999, 74, 3, "Elegant sarees for special occasions"));
        
        // Women's Footwear & Accessories
        allProducts.put(401, new Product(401, "Sports Shoes", 599, 12, 4, "Sports shoes for women"));
        allProducts.put(402, new Product(402, "Casual Shoes", 499, 45, 4, "Casual wear shoes"));
        
        // Boy kid
        allProducts.put(501, new Product(501, "T-shirts", 399, 45, 5, "Comfortable t-shirts for boys"));
        allProducts.put(502, new Product(502, "Shorts", 499, 78, 5, "Shorts for boys"));
        
        // Girl kid
        allProducts.put(601, new Product(601, "T-shirts", 499, 100, 6, "Colorful t-shirts for girls"));
        allProducts.put(602, new Product(602, "Ethnic Set", 899, 50, 6, "Traditional ethnic sets for girls"));
        
        // Appliances
        allProducts.put(701, new Product(701, "Washer & Dryer", 15999, 45, 7, "Washing machine and dryer"));
        allProducts.put(702, new Product(702, "Fans", 3999, 78, 7, "Ceiling and table fans"));
        
        // Electronics
        allProducts.put(801, new Product(801, "Laptops", 16999, 72, 8, "High-performance laptops"));
        allProducts.put(802, new Product(802, "Mobiles", 13999, 12, 8, "Smartphones with latest features"));
        
        // Food & Beverages
        allProducts.put(901, new Product(901, "Chocolates", 200, 5, 9, "Assorted chocolates"));
        allProducts.put(902, new Product(902, "Nuts & Dry Fruits", 1299, 10, 9, "Healthy nuts and dry fruits"));
    }
    
    private static void showAuthMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Sign Up");
        System.out.println("3. Exit");
        System.out.print("Please choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                signUp();
                break;
            case 3:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\nWelcome, " + currentCustomer.getName() + "!");
        System.out.println("1. Shop by Category");
        System.out.println("2. View Cart");
        System.out.println("3. Checkout");
        System.out.println("4. View Order History");
        System.out.println("5. Logout");
        System.out.print("Please choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                showCategories();
                break;
            case 2:
                viewCart();
                break;
            case 3:
                checkout();
                break;
            case 4:
                viewOrderHistory();
                break;
            case 5:
                currentCustomer = null;
                cart.clearCart();
                System.out.println("Logged out successfully.");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static void showCategories() {
        System.out.println("\nCategories:");
        System.out.println("1. Men's Clothing");
        System.out.println("2. Men's Footwear & Accessories");
        System.out.println("3. Women's Clothing");
        System.out.println("4. Women's Footwear & Accessories");
        System.out.println("5. Boy Kid");
        System.out.println("6. Girl Kid");
        System.out.println("7. Appliances");
        System.out.println("8. Electronics");
        System.out.println("9. Food & Beverages");
        System.out.println("10. Back to Main Menu");
        System.out.print("Please choose a category: ");
        
        int choice = getIntInput();
        
        if (choice >= 1 && choice <= 9) {
            showProductsByCategory(choice);
        } else if (choice != 10) {
            System.out.println("Invalid option. Please try again.");
        }
    }
    
    private static void showProductsByCategory(int category) {
        System.out.println("\n" + getCategoryName(category) + ":");
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-25s | %-12s | %-15s | %-10s |\n", "Product ID", "Name", "Price (₹)", "Availability", "Category");
        System.out.println("-------------------------------------------------------------------------------------------------");
        
        for (Product product : allProducts.values()) {
            if (product.getCategory() == category) {
                System.out.printf("| %-15s | %-25s | ₹%-11.2f | %-15d | %-10s |\n", 
                        product.getProductId(),
                        product.getProductName(), 
                        product.getProductPrice(), 
                        product.getProductAvailability(),
                        product.getCategoryName());
            }
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
        
        System.out.print("Enter Product ID to add to cart (0 to go back): ");
        int productId = getIntInput();
        
        if (productId == 0) {
            return;
        }
        
        Product selectedProduct = allProducts.get(productId);
        if (selectedProduct != null && selectedProduct.getCategory() == category) {
            System.out.print("Enter quantity: ");
            int quantity = getIntInput();
            
            if (quantity > 0 && quantity <= selectedProduct.getProductAvailability()) {
                cart.addToCart(selectedProduct, quantity);
                System.out.println(quantity + " x " + selectedProduct.getProductName() + " added to cart.");
            } else {
                System.out.println("Invalid quantity or insufficient stock.");
            }
        } else {
            System.out.println("Invalid Product ID.");
        }
        
        System.out.print("Do you want to continue shopping in this category? (yes/no): ");
        String continueShopping = sc.nextLine().toLowerCase();
        
        if (continueShopping.equals("yes") || continueShopping.equals("y")) {
            showProductsByCategory(category);
        }
    }
    
    private static String getCategoryName(int category) {
        switch (category) {
            case 1: return "Men's Clothing";
            case 2: return "Men's Footwear & Accessories";
            case 3: return "Women's Clothing";
            case 4: return "Women's Footwear & Accessories";
            case 5: return "Boy Kid";
            case 6: return "Girl Kid";
            case 7: return "Appliances";
            case 8: return "Electronics";
            case 9: return "Food & Beverages";
            default: return "Unknown Category";
        }
    }
    
    private static void viewCart() {
        cart.displayCart();
        
        if (cart.getItems().isEmpty()) {
            return;
        }
        
        System.out.println("\n1. Continue Shopping");
        System.out.println("2. Checkout");
        System.out.println("3. Remove Item");
        System.out.println("4. Back to Main Menu");
        System.out.print("Please choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                showCategories();
                break;
            case 2:
                checkout();
                break;
            case 3:
                removeItemFromCart();
                break;
            case 4:
                // Just return to main menu
                break;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private static void removeItemFromCart() {
        List<Product> items = cart.getItems();
        
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        
        System.out.println("Select item to remove:");
        for (int i = 0; i < items.size(); i++) {
            Product product = items.get(i);
            System.out.println((i + 1) + ". " + product.getProductName() + " x " + product.getQuantity());
        }
        System.out.println((items.size() + 1) + ". Cancel");
        
        int choice = getIntInput();
        
        if (choice > 0 && choice <= items.size()) {
            Product selectedProduct = items.get(choice - 1);
            System.out.print("Enter quantity to remove: ");
            int quantity = getIntInput();
            
            if (quantity > 0 && quantity <= selectedProduct.getQuantity()) {
                cart.removeFromCart(selectedProduct.getProductId(), quantity);
                System.out.println("Item removed from cart.");
            } else {
                System.out.println("Invalid quantity.");
            }
        } else if (choice != items.size() + 1) {
            System.out.println("Invalid option.");
        }
    }
    
    private static void checkout() {
        if (cart.getItems().isEmpty()) {
            System.out.println("Your cart is empty. Nothing to checkout.");
            return;
        }
        
        System.out.println("\nCheckout Summary:");
        cart.displayCart();
        
        System.out.print("\nProceed to payment? (yes/no): ");
        String confirm = sc.nextLine().toLowerCase();
        
        if (confirm.equals("yes") || confirm.equals("y")) {
            // Process payment
            System.out.println("\nSelect Payment Method:");
            System.out.println("1. Cash on Delivery");
            System.out.println("2. UPI");
            System.out.println("3. Credit/Debit Card");
            System.out.print("Enter your choice: ");
            
            int paymentMethod = getIntInput();
            processPayment(paymentMethod);
            
            // Create order
            String orderId = "ORD" + System.currentTimeMillis();
            Order order = new Order(orderId, cart.getItems(), cart.calculateTotalPrice(), currentCustomer);
            orderManager.addOrder(order);
            
            System.out.println("\nOrder placed successfully!");
            System.out.println("Order ID: " + orderId);
            System.out.println("Expected delivery date: " + getDeliveryDate());
            
            order.displayOrder();
            
            cart.clearCart();
            
            System.out.print("Do you want to shop more? (yes/no): ");
            String shopMore = sc.nextLine().toLowerCase();
            
            if (shopMore.equals("yes") || shopMore.equals("y")) {
                showCategories();
            }
        } else {
            System.out.println("Checkout cancelled.");
        }
    }
    
    private static void processPayment(int method) {
        switch (method) {
            case 1:
                System.out.println("Payment method selected: Cash on Delivery");
                break;
            case 2:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();
                System.out.println("Payment request sent to " + upiId);
                System.out.println("Payment successful via UPI!");
                break;
            case 3:
                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();
                System.out.print("Enter Expiry Date (MM/YY): ");
                String expiry = sc.nextLine();
                System.out.print("Enter CVV: ");
                String cvv = sc.nextLine();
                System.out.println("Payment successful via Card!");
                break;
            default:
                System.out.println("Invalid payment method. Using Cash on Delivery.");
        }
    }
    
    private static String getDeliveryDate() {
        // Simple delivery date calculation (3 days from now)
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 3);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        return sdf.format(cal.getTime());
    }
    
    private static void viewOrderHistory() {
        List<Order> orders = orderManager.getCustomerOrders(currentCustomer);
        
        if (orders.isEmpty()) {
            System.out.println("You haven't placed any orders yet.");
            return;
        }
        
        System.out.println("\nYour Order History:");
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
            System.out.println((i + 1) + ". Order #" + order.getOrderId() + 
                              " - Date: " + sdf.format(order.getOrderDate()) + 
                              " - Total: ₹" + order.getTotalAmount() + 
                              " - Status: " + order.getStatus());
        }
        
        System.out.print("\nSelect an order to view details (0 to go back): ");
        int choice = getIntInput();
        
        if (choice > 0 && choice <= orders.size()) {
            Order selectedOrder = orders.get(choice - 1);
            selectedOrder.displayOrder();
            
            System.out.println("\nPress enter to continue...");
            sc.nextLine();
        }
    }
    
    private static void login() {
        System.out.println("\nLogin");
        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();
        
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        
        User user = userManager.authenticateUser(phone, password);
        
        if (user != null) {
            currentCustomer = user.getCustomer();
            System.out.println("Login successful! Welcome back, " + currentCustomer.getName() + "!");
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }
    
    private static void signUp() {
        System.out.println("\nSign Up");
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your age: ");
        int age = getIntInput();
        
        String phone;
        while (true) {
            System.out.print("Enter your phone number (10 digits, not starting with 0): ");
            phone = sc.nextLine();
            if (isValidPhone(phone)) {
                break;
            } else {
                System.out.println("Invalid phone number. Please enter a 10-digit number not starting with 0.");
            }
        }
        
        String email;
        while (true) {
            System.out.print("Enter your email (must include @gmail.com): ");
            email = sc.nextLine();
            if (isValidEmail(email)) {
                break;
            } else {
                System.out.println("Invalid email. Please enter a valid Gmail address.");
            }
        }
        
        System.out.print("Enter your address: ");
        String address = sc.nextLine();
        
        long pinCode;
        while (true) {
            System.out.print("Enter your PIN code: ");
            pinCode = getLongInput();
            if (isValidPinCode(pinCode)) {
                break;
            } else {
                System.out.println("We don't service this area yet. Please enter a valid PIN code.");
            }
        }
        
        String password;
        while (true) {
            System.out.print("Create a password: ");
            password = sc.nextLine();
            if (password.length() >= 4) {
                break;
            } else {
                System.out.println("Password must be at least 4 characters long.");
            }
        }
        
        String placeName = getPlaceName(pinCode);
        Customer newCustomer = new Customer(name, age, email, address, Long.parseLong(phone), pinCode, placeName, password);
        User newUser = new User(phone, password, newCustomer);
        
        boolean success = userManager.registerUser(newUser);
        
        if (success) {
            currentCustomer = newCustomer;
            System.out.println("Registration successful! Welcome, " + name + "!");
        } else {
            System.out.println("Registration failed. Phone number might already be registered.");
        }
    }
    
    private static boolean isValidPhone(String phone) {
        return phone.matches("[1-9][0-9]{9}");
    }
    
    private static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$");
    }
    
    private static boolean isValidPinCode(long pinCode) {
        int[] validCodes = {502329, 500085, 500062, 500039, 500034, 500081, 500006, 500080};
        for (int code : validCodes) {
            if (pinCode == code) {
                return true;
            }
        }
        return false;
    }
    
    private static String getPlaceName(long pinCode) {
        switch ((int) pinCode) {
            case 502329: return "Sangareddy";
            case 500085: return "Jntu Kukatpally";
            case 500062: return "ECIL";
            case 500039: return "Boduppal";
            case 500034: return "Banjara Hills";
            case 500081: return "Madhapur";
            case 500006: return "Dhoolpet";
            case 500080: return "Gandhinagar";
            default: return "Unknown";
        }
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    private static long getLongInput() {
        while (true) {
            try {
                return Long.parseLong(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}