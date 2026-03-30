import java.util.*; 
interface PaymentMethod { 
void processPayment(double amount); 
} 
abstract class Product { 
private String id; 
private String name; 
private double price; 
public Product(String id, String name, double price) { 
this.id = id; 
        this.name = name; 
        this.price = price; 
    } 
    public String getName() { return name; } 
    public double getPrice() { return price; } 
    public abstract String getDescription(); 
    @Override 
    public String toString() { 
        return String.format("[%s] %s - $%.2f", this.getClass().getSimpleName(), name, 
price); 
    } 
} 
class Electronics extends Product { 
    private String brand; 
    public Electronics(String id, String name, double price, String brand) { 
        super(id, name, price); 
        this.brand = brand; 
    } 
    @Override 
    public String getDescription() { 
        return "Brand: " + brand + " (1 Year Warranty)"; 
    } 
} 
class Clothing extends Product { 
    private String size; 
    public Clothing(String id, String name, double price, String size) { 
        super(id, name, price); 
        this.size = size; 
    } 
    @Override 
    public String getDescription() { 
        return "Size: " + size + " (Cotton Blend)"; 
    } 
} 
class CreditCardPayment implements PaymentMethod { 
    private String cardNumber; 
    public CreditCardPayment(String cardNumber) { 
        this.cardNumber = cardNumber; 
    } 
    @Override 
    public void processPayment(double amount) { 
        System.out.println("Processing Credit Card Payment of $" + amount); 
        System.out.println("Card Used: ****-****-****-" + 
cardNumber.substring(cardNumber.length() - 4)); 
        System.out.println("Payment Successful!"); 
    } 
} 
class PayPalPayment implements PaymentMethod { 
    private String email; 
 
    public PayPalPayment(String email) { 
        this.email = email; 
    } 
    @Override 
    public void processPayment(double amount) { 
        System.out.println("Processing PayPal Payment of $" + amount); 
        System.out.println("PayPal Account: " + email); 
        System.out.println("Payment Successful!"); 
    } 
} 
class ShoppingCart { 
    private List<Product> items = new ArrayList<>(); 
    public void addItem(Product p) { items.add(p); } 
    public double calculateTotal() { 
        double total = 0; 
        for (Product p : items) total += p.getPrice(); 
        return total; 
    } 
    public void displayCart() { 
        System.out.println("\n--- Current Cart ---"); 
        for (Product p : items) { 
            System.out.println(p + " | " + p.getDescription()); 
        } 
        System.out.println("Total: $" + calculateTotal()); 
    } 
    public boolean isEmpty() { return items.isEmpty(); } 
} 
class Customer { 
    private String name; 
    private String address; 
    private ShoppingCart cart; 
    public Customer(String name, String address) { 
        this.name = name; 
        this.address = address; 
        this.cart = new ShoppingCart(); 
    } 
    public ShoppingCart getCart() { return cart; } 
    public void checkout(PaymentMethod method) { 
        double amount = cart.calculateTotal(); 
        if (amount > 0) { 
            System.out.println("\n>>> Order Summary for " + name); 
            System.out.println("Shipping to: " + address); 
            method.processPayment(amount);  
            System.out.println("Order Dispatched!"); 
        } else { 
            System.out.println("Cart is empty. Add items before checkout."); 
        } 
    } 
} 
public class OnlineShopping { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.println("=== WELCOME TO ONLINE SHOPPING ==="); 
        System.out.print("Enter Your Name: "); 
        String name = sc.nextLine(); 
        System.out.print("Enter Shipping Address: "); 
        String addr = sc.nextLine(); 
        Customer customer = new Customer(name, addr); 
        boolean shopping = true; 
        while (shopping) { 
            System.out.println("\n1. Add Smart TV ($500)"); 
            System.out.println("2. Add Designer Jacket ($120)"); 
            System.out.println("3. View Cart"); 
            System.out.println("4. Checkout"); 
            System.out.println("5. Cancel & Exit"); 
            System.out.print("Select: ");           
            String choice = sc.nextLine(); 
            switch (choice) { 
                case "1": 
                    customer.getCart().addItem(new Electronics("E1", "Smart TV", 500.0,"Samsung")); 
                    System.out.println("Added TV to cart."); 
                    break; 
                case "2": 
                    customer.getCart().addItem(new Clothing("C1", "Jacket", 120.0, "XL")); 
                    System.out.println("Added Jacket to cart."); 
                    break; 
                case "3": 
                    customer.getCart().displayCart(); 
                    break; 
                case "4": 
                    if (customer.getCart().isEmpty()) { 
                        System.out.println("Cart is empty!"); 
                        break; 
                    } 
                    System.out.println("Select Payment: 1. Credit Card  2. PayPal"); 
                    String pType = sc.nextLine(); 
                    PaymentMethod payment = (pType.equals("1")) ? new CreditCardPayment("1234567812345678") : new PayPalPayment("user@example.com");                
                    customer.checkout(payment); 
                    shopping = false; 
                    break; 
                case "5": 
                    shopping = false; 
                    System.out.println("Goodbye!"); 
                    break; 
                default: 
                    System.out.println("Invalid Selection."); 
            } 
        } 
    } 
}