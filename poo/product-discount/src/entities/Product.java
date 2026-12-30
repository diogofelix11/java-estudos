package entities;

public class Product {
    private String name;
    private Double price;

    public Product() {
    }

    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void discount(double pct) {
        price -= price * (pct / 100.0);
    }
    @Override
    public String toString() {
        return "Product data: " + name + ", " + String.format("R$ %.2f", price);
    }
}
