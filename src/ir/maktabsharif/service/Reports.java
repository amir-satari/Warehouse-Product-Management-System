package ir.maktabsharif.service;

//• Total number of products.
//• Average product price.
//• Most expensive product.

import ir.maktabsharif.model.Product;
import ir.maktabsharif.repository.Impl.ProductRepoImpl;

import java.util.List;
import java.util.OptionalDouble;

public class Reports {

    ProductRepoImpl productRepo;

    public Reports(){
        this.productRepo = new ProductRepoImpl();
    }

    public void totalNumberOfProducts(){
        System.out.println("Total number of products "+productRepo.findAll().stream().count());
    }

    public void averageProductPrice(){
        System.out.println("Average product price "+productRepo.findAll().stream().mapToDouble(e ->e.getPrice()).average());
    }

    public void mostExpensiveProduct(){
        List<Product> products = productRepo.findAll();
        Double d = products.stream().mapToDouble(e -> e.getPrice()).max().getAsDouble();
        products.stream().filter(e -> e.getPrice().equals(d)).forEach(System.out::println);
    }
}
