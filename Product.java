public class Product {

    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = isValidName(name) ? name : "Unnamed";
        this.price = isValidPrice(price) ? price : 0.0;
        this.stock = isValidStock(stock) ? stock : 0;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public boolean setName(String newName) {
        if (isValidName(newName)) {
            this.name = newName;
            return true;
        }
        return false;
    }

    public boolean setPrice(double newPrice) {
        if (isValidPrice(newPrice)) {
            this.price = newPrice;
            return true;
        }
        return false;
    }

    public boolean setStock(int newStock) {
        if (isValidStock(newStock)) {
            this.stock = newStock;
            return true;
        }
        return false;
    }

    private boolean isValidName(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean isValidPrice(double value) {
        return value > 0;
    }

    private boolean isValidStock(int value) {
        return value >= 0;
    }
}
