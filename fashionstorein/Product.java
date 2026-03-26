package fashionstorein;

public class Product {
    private int productId;
    private String name;
    private String category;
    private String size;
    private String color;
    private int quantity;
    private double price;

    public Product() {}

    public Product(String name, String category, String size, String color, int quantity, double price) {
        this.name = name;
        this.category = category;
        this.size = size;
        this.color = color;
        this.quantity = quantity;
        this.price = price;
    }

   
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}