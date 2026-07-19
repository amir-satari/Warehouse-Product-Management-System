package ir.maktabsharif.service.thread;

import ir.maktabsharif.model.Product;
import ir.maktabsharif.service.Impl.ProductServiceImpl;

public class FirstThread extends Thread{

    ProductServiceImpl productService;

    public FirstThread(){
        this.productService = new ProductServiceImpl();
    }

    @Override
    public void run(){
        System.out.println("Employee 1 is registering products...");

        try {
            Thread.sleep(1000);
            Product product = new Product("First Thread",36.2,12);
            productService.add(product);
            System.out.println("Employee 1 finished.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
