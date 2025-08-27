package computer;

public class Computer {
    private String name;
    private double price;
    private String category;  
    private int quantity;    

    public Computer(String name, double price, String category, int quantity) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    // Getter and setter methods
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Computer{name='" + name + "', price=" + price + ", category='" + category + "', quantity=" + quantity + "}";
    }
}
