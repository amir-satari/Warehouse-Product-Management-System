package ir.maktabsharif.service.Impl;

import ir.maktabsharif.exception.DatabaseOperationException;
import ir.maktabsharif.exception.InvalidDataException;
import ir.maktabsharif.exception.SupplierNotFoundException;
import ir.maktabsharif.exception.BusinessException;
import ir.maktabsharif.model.Supplier;
import ir.maktabsharif.repository.Impl.SupplierRepoImpl;
import ir.maktabsharif.service.GenericService;

import java.util.List;
import java.util.Optional;

//Supplier Validation
//When creating or updating a supplier:
//• Company name must not be empty.
//• Phone number must not be empty.
public class SupplierServiceImpl implements GenericService<Supplier,Integer> {
    SupplierRepoImpl supplierRepo;

    public SupplierServiceImpl(){
        this.supplierRepo = new SupplierRepoImpl();
    }


    private void validation(Supplier supplier){
        if (supplier.getCompanyName().isBlank()) throw new BusinessException("company name is empty");
        if (supplier.getPhone().isBlank()) throw new BusinessException("phone is empty");
    }


    @Override
    public Optional<Supplier> add(Supplier supplier){
        validation(supplier);
        try {
            supplierRepo.save(supplier);
            return Optional.of(supplier);
        }catch (InvalidDataException | DatabaseOperationException e){
            throw new BusinessException("added field");
        }

    }

    @Override
    public Optional<Supplier> findById(Integer id){
        try {
            return Optional.of(supplierRepo.findByID(id));
        }catch (SupplierNotFoundException | DatabaseOperationException e){
            throw new SupplierNotFoundException("your id Supplier not found");
        }
    }

    @Override
    public List<Supplier> findAll()throws DatabaseOperationException{
        return supplierRepo.findAll();
    }

    @Override
    public Optional<Supplier> update(Supplier supplier){
        validation(supplier);
        try {
            supplierRepo.findByID(supplier.getId());
            supplierRepo.update(supplier);
            return Optional.of(supplier);
        }catch (SupplierNotFoundException | DatabaseOperationException e){
            throw new SupplierNotFoundException("supplier is not founded");
        }

    }

    @Override
    public void delete(Integer id){
        try {
            supplierRepo.findByID(id);
           supplierRepo.delete(id);

        }catch (SupplierNotFoundException | DatabaseOperationException e){
            throw new SupplierNotFoundException("supplier is not deleted");
        }
    }
}
