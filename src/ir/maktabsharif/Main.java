package ir.maktabsharif;

import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.exception.ProductNotFoundException;
import ir.maktabsharif.exception.SupplierNotFoundException;
import ir.maktabsharif.model.Product;
import ir.maktabsharif.model.Supplier;
import ir.maktabsharif.service.Impl.ProductServiceImpl;
import ir.maktabsharif.service.Reports;
import ir.maktabsharif.service.Impl.SupplierServiceImpl;
import ir.maktabsharif.service.thread.FirstThread;
import ir.maktabsharif.service.thread.SecondThread;
import ir.maktabsharif.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.zip.DataFormatException;

//1. Add Product
//2. Show All Products
//3. Update Product
//4. Delete Product
//5. Add Supplier
//7. Update Supplier
//6. Show All Suppliers
//7. Update Supplier
//8. Delete Supplier
//9. Reports
//10. Thread Simulation
//11. Exit
public class Main {

    public static Scanner scanner = new Scanner(System.in);
    public static ProductServiceImpl productService = new ProductServiceImpl();
    public static SupplierServiceImpl supplierService = new SupplierServiceImpl();
    public static Reports reports = new Reports();
    public static FirstThread firstThread = new FirstThread();
    public static SecondThread secondThread = new SecondThread();

    public static void main(String[] args)  {

        start();

        while (true){
            System.out.print("menu:\n" +
                    "1. Add Product\n" +
                    "2. Show All Products\n" +
                    "3. Update Product\n" +
                    "4. Delete Product\n" +
                    "5. Add Supplier\n" +
                    "7. Update Supplier\n" +
                    "6. Show All Suppliers\n" +
                    "7. Update Supplier\n" +
                    "8. Delete Supplier\n" +
                    "9. Reports\n" +
                    "10. Thread Simulation\n" +
                    "11. Exit\n" +
                    "enter your menu => ");
            int menu = scanner.nextInt();

            switch (menu){
                case 1:
                    addProduct();
                    break;
                case 2:
                    showAllProducts();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    addSupplier();
                    break;
                case 6:
                    showAllSuppliers();
                    break;
                case 7:
                    updateSupplier();
                    break;
                case 8:
                    deleteSupplier();
                    break;
                case 9:
                    Reports();
                    break;
                case 10:
                    threadSimulation();
                    break;
                case 11:
                    return;
                default:
                    System.out.println("your menu not founded !");
            }
        }


    }

    public static void addProduct() {
        System.out.println("enter the name : ");
        String name = scanner.next();

        System.out.println("enter the price : ");
        Double price = scanner.nextDouble();

        System.out.println("enter the quantity : ");
        Integer quantity = scanner.nextInt();

        Product product = new Product(name, price, quantity);
        try {
            productService.add(product);
            System.out.println("Products Add Successfully => " + product);
        } catch (BusinessException e) {
            System.out.println("your product is invalidation data. pleas try again");
        }
    }

    public static void showAllProducts() {
        List<Product> products = productService.findAll();
        products.stream().forEach(System.out::println);
    }

    public static void updateProduct() {
        System.out.println("enter the id : ");
        int id = scanner.nextInt();

        try {
            productService.findById(id);

            System.out.println("enter the name : ");
            String name = scanner.next();

            System.out.println("enter the price : ");
            Double price = scanner.nextDouble();

            System.out.println("enter the quantity : ");
            Integer quantity = scanner.nextInt();

            Product product = new Product(name, price, quantity);
            product.setId(id);

            productService.update(product);
            System.out.println("product is update => " + product);

            System.out.println();
        } catch (ProductNotFoundException e) {
            System.out.println("your id not found . pleas try again");
        }


    }

    public static void deleteProduct() {
        System.out.println("enter the id : ");
        int id = scanner.nextInt();
        try {
            productService.delete(id);
            System.out.println("your product deleted successfully");
        } catch (ProductNotFoundException e) {
            System.out.println("your id not found pleas try again!");
        }
    }



    public static void addSupplier() {
        System.out.println("enter the companyName : ");
        String companyName = scanner.next();

        System.out.println("enter the phone : ");
        String phone = scanner.next();

        Supplier supplier = new Supplier(companyName, phone);

        try {
            supplierService.add(supplier);
            System.out.println("Supplier add successfully => " + supplier);

        } catch (BusinessException e) {
            System.out.println("something ew wrong in added");
        }
    }

    public static void showAllSuppliers() {
        List<Supplier> suppliers = supplierService.findAll();
        suppliers.stream().forEach(System.out::println);
    }

    public static void updateSupplier() {

        System.out.println("enter the id : ");
        int id = scanner.nextInt();

        try {
            supplierService.findById(id);

            System.out.println("enter the companyName : ");
            String companyName = scanner.next();

            System.out.println("enter the phone : ");
            String phone = scanner.next();

            Supplier supplier = new Supplier(companyName, phone);
            supplier.setId(id);

            supplierService.update(supplier);
            System.out.println("Supplier is update => " + supplier);


        } catch (SupplierNotFoundException e) {
            System.out.println("your id not founded . pleas try again!");
        }


    }

    public static void deleteSupplier(){
        System.out.println("enter the id : ");
        int id = scanner.nextInt();
        try {
            supplierService.delete(id);
            System.out.println("your supplier is deleted");
        }catch (SupplierNotFoundException e){
            System.out.println("your id not founded pleas try again!");
        }
    }


    public static void totalNumberOfProducts(){
        reports.totalNumberOfProducts();
    }
    public static void averageProductPrice(){
        reports.averageProductPrice();
    }
    public static void mostExpensiveProduct(){
        try {
            reports.mostExpensiveProduct();
        }catch (NoSuchElementException e){
            System.out.println("you dont have products");
        }

    }

    public static void Reports(){
        totalNumberOfProducts();
        averageProductPrice();
        mostExpensiveProduct();
    }



    public static void threadSimulation(){
        firstThread.setName("1 ");
        firstThread.start();

        secondThread.setName("2 ");
        secondThread.start();
        try {
            secondThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }



    public static void start(){
        Product product1 = new Product("Laptop", 450.0, 10);
        Product product2 = new Product("Mouse", 850.0, 50);
        Product product3 = new Product("Keyboard", 18.0, 30);
        Product product4 = new Product("Monitor", 125.0, 15);
        Product product5 = new Product("Headphone", 32.0, 20);


        Supplier supplier1 = new Supplier("Pars Electronics", "09121234567");
        Supplier supplier2 = new Supplier("Arya Trading", "09123456789");
        Supplier supplier3 = new Supplier("Green Food Co.", "09351234567");


        productService.add(product1);
        productService.add(product2);
        productService.add(product3);
        productService.add(product4);
        productService.add(product5);


        supplierService.add(supplier1);
        supplierService.add(supplier2);
        supplierService.add(supplier3);
    }





}
