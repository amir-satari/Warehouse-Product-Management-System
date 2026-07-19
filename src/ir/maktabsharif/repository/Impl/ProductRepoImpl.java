package ir.maktabsharif.repository.Impl;

import ir.maktabsharif.exception.DatabaseOperationException;
import ir.maktabsharif.exception.InvalidDataException;
import ir.maktabsharif.exception.ProductNotFoundException;
import ir.maktabsharif.exception.SupplierNotFoundException;
import ir.maktabsharif.model.Product;
import ir.maktabsharif.repository.GenericRepository;
import ir.maktabsharif.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepoImpl implements GenericRepository<Product,Integer> {
    @Override
    public Product save(Product product) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "INSERT INTO Product(name, price, quantity) VALUES (?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getName());
            ps.setDouble(2,product.getPrice());
            ps.setInt(3,product.getQuantity());


            int rowsAffected = ps.executeUpdate();

            try (ResultSet resultSet = ps.getGeneratedKeys()){
                if (rowsAffected > 0 && resultSet.next()) {
                    product.setId(resultSet.getInt(1));
                    return product;
                }
                throw new InvalidDataException("Failed to save product.");
            }

        } catch (SQLException e) {
            throw new DatabaseOperationException("save product failed",e);

        }
    }

    @Override
    public Product findByID(Integer integer) {
        Connection connection = DatabaseConnection.getConnectio();
        String query ="SELECT * from Product where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setInt(1,integer);
            try (ResultSet resultSet = ps.executeQuery()){
                if (resultSet.next()){
                    Product product = new Product(
                            resultSet.getString(2),
                            resultSet.getDouble(3),
                            resultSet.getInt(4)
                    );
                    product.setId(resultSet.getInt(1));
                    return product;
                }else {
                    throw new ProductNotFoundException("The requested value was not found");
                }
            }
        }catch (SQLException e){
            throw new DatabaseOperationException("cant find by id ",e);
        }
    }

    @Override
    public List<Product> findAll() {
        Connection connection = DatabaseConnection.getConnectio();
        List<Product> products = new ArrayList<>();
        String query = "SELECT * FROM Product";
        try (PreparedStatement ps = connection.prepareStatement(query)){

            ResultSet resultSet = ps.executeQuery();

            while (resultSet.next()){
                Product product = new Product(
                        resultSet.getString(2),
                        resultSet.getDouble(3),
                        resultSet.getInt(4)
                );
                product.setId(resultSet.getInt(1));
                products.add(product);
            }
            return products;

        }catch (SQLException e){
            throw new DatabaseOperationException("something we wrong ",e);
        }
    }

    @Override
    public Product update(Product product) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "UPDATE product set name = ? , price = ? ,quantity = ? where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,product.getName());
            ps.setDouble(2,product.getPrice());
            ps.setInt(3,product.getQuantity());

            ps.setInt(4,product.getId());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0){
                return product;
            }else {
                throw new ProductNotFoundException("update failed!");
            }

        }catch (SQLException e){
            throw new DatabaseOperationException("Update is wrong !",e);
        }

    }

    @Override
    public boolean delete(Integer integer) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "DELETE from product where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setInt(1,integer);
            int roesAffects = ps.executeUpdate();
            if (roesAffects > 0){
                return true;
            }else {
                throw new ProductNotFoundException("element is not found");
            }

        }catch (SQLException e){
            throw new DatabaseOperationException("delete is failed",e);
        }
    }
}
