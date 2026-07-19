package ir.maktabsharif.repository;

import ir.maktabsharif.model.BaseModel;

import java.util.List;

//• Save
//• FindById
//• FindAll
//• Update
//• Delete
public interface GenericRepository <T extends BaseModel<ID>,ID extends Number>{

    T save(T t);

    T findByID(ID id);

    List<T> findAll();

    T update(T t);

    boolean delete(ID id);

}
