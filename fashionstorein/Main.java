package fashionstorein;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO productDAO = new ProductDAO();
        OrderDAO orderDAO = new OrderDAO();

        while (true) {
            System.out.println("\n--- Fashion Store Inventory ---");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Delete Product");
            System.out.println("4. View All Products");
            System.out.println("5. Add Order");
            System.out.println("6. View All Orders");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Size: ");
                    String size = sc.nextLine();
                    System.out.print("Color: ");
                    String color = sc.nextLine();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine(); // consume newline
                    Product product = new Product(name, category, size, color, quantity, price);
                    productDAO.addProduct(product);
                    break;

                case 2:
                    System.out.print("Product ID to update: ");
                    int pid = sc.nextInt();
                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();
                    sc.nextLine();
                    productDAO.updateProductQuantity(pid, newQty);
                    break;

                case 3:
                    System.out.print("Product ID to delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine();
                    productDAO.deleteProduct(delId);
                    break;

                case 4:
                    List<Product> products = productDAO.getAllProducts();
                    System.out.println("ID | Name | Category | Size | Color | Quantity | Price");
                    for (Product p : products) {
                        System.out.println(p.getProductId() + " | " + p.getName() + " | " + p.getCategory() + " | " +
                                p.getSize() + " | " + p.getColor() + " | " + p.getQuantity() + " | " + p.getPrice());
                    }
                    break;

                case 5:
                    System.out.print("Product ID: ");
                    int opid = sc.nextInt();
                    System.out.print("Quantity: ");
                    int oQty = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Order Date (YYYY-MM-DD): ");
                    String dateStr = sc.nextLine();
                    Date orderDate = null;
                    try {
                        orderDate = Date.valueOf(dateStr);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid date format! Use YYYY-MM-DD.");
                        break;
                    }
                    Order order = new Order(opid, oQty, orderDate);
                    orderDAO.addOrder(order);
                    break;

                case 6:
                    List<Order> orders = orderDAO.getAllOrders();
                    System.out.println("OrderID | ProductID | Quantity | OrderDate");
                    for (Order o : orders) {
                        System.out.println(o.getOrderId() + " | " + o.getProductId() + " | " +
                                o.getQuantity() + " | " + o.getOrderDate());
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}