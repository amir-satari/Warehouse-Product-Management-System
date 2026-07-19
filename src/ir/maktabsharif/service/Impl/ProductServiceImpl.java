package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.*;
import ir.maktabsharif.model.Product;
import ir.maktabsharif.repository.Impl.ProductRepoImpl;
import ir.maktabsharif.service.GenericService;

import java.util.List;
import java.util.Optional;

//Product Validation
//When creating or updating a product:
//• Product name must not be empty.
//• Product price cannot be negative.
//• Product quantity cannot be negative.
public class ProductServiceImpl implements GenericService<Product,Integer> {

    ProductRepoImpl productRepo;

    public ProductServiceImpl(){
        this.productRepo = new ProductRepoImpl();
    }

    private void validation(Product product){
        if (product.getName().isBlank()) throw new BusinessException("product name is empty");
        if (product.getPrice()<0) throw new BusinessException("product price is negative");
        if (product.getQuantity()<0) throw new BusinessException("product quantity is negative");
    }


    @Override
    public Optional<Product> add(Product product) {
        validation(product);
        try {
            productRepo.save(product);
            return Optional.of(product);
        }catch (InvalidDataException | DatabaseOperationException e){
            System.out.println("Product It did not add correctly ");
        }
        return Optional.empty();
    }

    @Override
    public Optional<Product> findById(Integer integer) {
        try {
            return Optional.of(productRepo.findByID(integer));
        }catch (ProductNotFoundException | DatabaseOperationException e){
            throw new ProductNotFoundException("product id not found!");
        }
    }

    @Override
    public List<Product> findAll() throws DatabaseOperationException{
        return productRepo.findAll();
    }

    @Override
    public Optional<Product> update(Product product) {
        validation(product);
        try {
            productRepo.findByID(product.getId());
            productRepo.update(product);
            return Optional.of(product);
        }catch (ProductNotFoundException | DatabaseOperationException e){
            System.out.println("Update failed, please try again.");
        }
        return Optional.empty();
    }

    @Override
    public void delete(Integer integer) {

        try {
            productRepo.findByID(integer);
            productRepo.delete(integer);
        }catch (ProductNotFoundException | DatabaseOperationException e){
            throw new ProductNotFoundException("product is not found for delete");
        }

    }
}
