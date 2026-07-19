package ir.maktabsharif.service.thread;

import ir.maktabsharif.model.Product;
import ir.maktabsharif.service.Impl.ProductServiceImpl;

public class SecondThread extends Thread{
    ProductServiceImpl productService ;

    public SecondThread(){
        this.productService = new ProductServiceImpl();
    }


    @Override
    public void run(){
        System.out.println("Employee 2 is registering products...");
        try {
            Thread.sleep(2000);

            Product product = new Product("Second Thread",250.2,10);
            productService.add(product);
            System.out.println("Employee 2 finished.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
