package com.assignment.ordermanagement;

import java.util.List;
import java.util.Scanner;

import com.assignment.ordermanagement.dao.OrdersDAO;
import com.assignment.ordermanagement.dao.ProductDAO;
import com.assignment.ordermanagement.entity.Product;

public class DriverClass {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ProductDAO productDao = new ProductDAO();
        OrdersDAO ordersDao = new OrdersDAO();

        while (true) {

            System.out.println("\n ORDER MANAGEMENT SYSTEM");
            System.out.println("1. Add a Product");
            System.out.println("2. View All Products present");
            System.out.println("3. View Product By ID");
            System.out.println("4. Update a Product Price by ID");
            System.out.println("5. Delete Product By ID");
            System.out.println("6. Place Order for products");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    scanner.nextLine();
                    Product product = new Product();
                    System.out.println("\n--- Add New Product ---");
                    System.out.print("Enter Product Name : ");
                    String name = scanner.nextLine();
                    product.setProdName(name);
                    System.out.print("Enter Product Description : ");
                    String description = scanner.nextLine();
                    product.setProdDesc(description);
                    System.out.print("Enter Product Price : ");
                    double price = scanner.nextDouble();
                    product.setPrice(price);
                    System.out.print("Enter Initial Stock Quantity : ");
                    int stock = scanner.nextInt();
                    product.setStock(stock);
                    productDao.addProduct(product);
                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- Product List ---");
                    List<Product> list = productDao.getAllProducts();
                    System.out.printf("%-5s %-20s %-12s %-10s%n", "ID", "Name", "Price", "Stock");
                    System.out.println("-------------------------------------------------------");
                    list.forEach(prod -> System.out.printf("%-5d %-20s %-12.2f %-10d%n",
                            prod.getProdId(), prod.getProdName(), prod.getPrice(), prod.getStock()));
                    break;

                case 3:
                    System.out.print("\nEnter Product ID: ");
                    long id = scanner.nextLong();
                    Product prod = productDao.getProductById(id);
                    if (prod != null) {
                        System.out.println("\n--- Product Details ---");
                        System.out.println("ID          : " + prod.getProdId());
                        System.out.println("Name        : " + prod.getProdName());
                        System.out.println("Description : " + prod.getProdDesc());
                        System.out.println("Price       : " + prod.getPrice());
                        System.out.println("Stock       : " + prod.getStock());
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.print("\nEnter Product ID: ");
                    long updateId = scanner.nextLong();
                    System.out.print("Enter New Price : ");
                    double newPrice = scanner.nextDouble();
                    productDao.updateProduct(updateId, newPrice);
                    System.out.println("Product updated successfully!");
                    break;

                case 5:
                    System.out.print("\nEnter Product ID: ");
                    long deleteId = scanner.nextLong();
                    productDao.delete(deleteId);
                    System.out.println("Product deleted successfully!");
                    break;

                case 6:
                    System.out.print("\nEnter Product ID: ");
                    long prodId = scanner.nextLong();
                    System.out.print("Enter Quantity  : ");
                    int quantity = scanner.nextInt();
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        break;
                    }
                    ordersDao.placeOrder(prodId, quantity);
                    break;

                case 7:
                    System.out.println("Thank you for using Order Management System.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}