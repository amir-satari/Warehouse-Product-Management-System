package ir.maktabsharif.repository.Impl;

import ir.maktabsharif.exception.*;
import ir.maktabsharif.model.Supplier;
import ir.maktabsharif.repository.GenericRepository;
import ir.maktabsharif.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierRepoImpl implements GenericRepository<Supplier, Integer> {
    @Override
    public Supplier save(Supplier supplier) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "INSERT INTO Supplier(company_name, phone) VALUES (?,?)";
        try (PreparedStatement ps = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, supplier.getCompanyName());
            ps.setString(2, supplier.getPhone());

            int rowsAffected = ps.executeUpdate();

            try (ResultSet resultSet = ps.getGeneratedKeys()){
                if (rowsAffected > 0 && resultSet.next()) {
                    supplier.setId(resultSet.getInt(1));
                    return supplier;
                }
                throw new InvalidDataException("Failed to save supplier.");
            }

        } catch (SQLException e) {
            throw new DatabaseOperationException("save supplier failed",e);

        }
    }

    @Override
    public Supplier findByID(Integer integer) {
        Connection connection = DatabaseConnection.getConnectio();
        String query ="SELECT * from Supplier where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setInt(1,integer);
            try (ResultSet resultSet = ps.executeQuery()){
                if (resultSet.next()){
                    Supplier supplier = new Supplier(
                            resultSet.getString(2),
                            resultSet.getString(3)
                    );
                    supplier.setId(resultSet.getInt(1));
                    return supplier;
                }else {
                    throw new SupplierNotFoundException("The requested value was not found");
                }
            }
        }catch (SQLException e){
            throw new DatabaseOperationException("cant find by id ",e);
        }
    }

    @Override
    public List<Supplier> findAll() {
        Connection connection = DatabaseConnection.getConnectio();
        List<Supplier> suppliers = new ArrayList<>();
        String query = "SELECT * FROM Supplier";
        try (PreparedStatement ps = connection.prepareStatement(query)){

            ResultSet resultSet = ps.executeQuery();

            while (resultSet.next()){
                Supplier supplier = new Supplier(
                        resultSet.getString(2),
                        resultSet.getString(3)
                );
                supplier.setId(resultSet.getInt(1));
                suppliers.add(supplier);
            }
            return suppliers;

        }catch (SQLException e){
            throw new DatabaseOperationException("something we wrong ",e);
        }
    }

    @Override
    public Supplier update(Supplier supplier) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "UPDATE Supplier set company_name = ? , phone =? where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setString(1,supplier.getCompanyName());
            ps.setString(2,supplier.getPhone());

            ps.setInt(3,supplier.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0){
                return supplier;
            }else {
                throw new SupplierNotFoundException("update failed!");
            }

        }catch (SQLException e){
            throw new DatabaseOperationException("Update is wrong !",e);
        }
    }

    @Override
    public boolean delete(Integer integer) {
        Connection connection = DatabaseConnection.getConnectio();
        String query = "DELETE from Supplier where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)){
            ps.setInt(1,integer);
            int roesAffects = ps.executeUpdate();
            if (roesAffects > 0){
                return true;
            }else {
                throw new SupplierNotFoundException("element is not found");
            }

        }catch (SQLException e){
            throw new DatabaseOperationException("delete is failed",e);
        }

    }
}
