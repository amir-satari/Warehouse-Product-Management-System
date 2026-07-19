package ir.maktabsharif.service;

import ir.maktabsharif.model.BaseModel;

import java.util.List;
import java.util.Optional;

public interface GenericService <T extends BaseModel<ID>,ID extends Number>{


    Optional<T> add(T t);

    Optional<T> findById(ID id);

    List<T> findAll();

    Optional<T> update(T t);

    void delete(ID id);
}
