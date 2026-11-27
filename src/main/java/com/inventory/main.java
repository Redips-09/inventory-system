package  com.inventory;

public class main {
    public static void main(String[] args) {
        Product p = new Product(1, 10, "Keyboard", 29.99);

        System.out.println("Name: " + p.getName());
        System.out.println("Quantity: " + p.getQuantity());

        p.addStock(5);

        System.out.println("Updated quantity: " + p.getQuantity());

	p.removeStock(2);

	System.out.println("Updated quantity: " + p.getQuantity());



 }
}
