package repository.custom.impl;

import db.DBConnection;
import model.Book;
import model.Customer;
import repository.custom.CustomerRepository;
import util.CrudUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerRepositoryImpl implements CustomerRepository {


    @Override
    public boolean save(Customer customer) throws SQLException {
        return CrudUtil.execute("INSERT INTO customer VALUES(?,?,?,?)",
                customer.getId(),
                customer.getName(),
                customer.getAddress(),
                customer.getSalary()
        );

    }

    @Override
    public boolean update(Customer customer) {
        return false;
    }

    @Override
    public boolean delete(String s) {
        return false;
    }

    @Override
    public Customer searchById(String id) throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer WHERE id=?", id);
        resultSet.next();
        return new Customer(
                resultSet.getString(1),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getDouble(4)
        );
    }

    @Override
    public List<Customer> getAll() throws SQLException {

        List<Customer> customerList = new ArrayList<>();

        ResultSet resultSet = CrudUtil.execute("SELECT * FROM customer");

        while (resultSet.next())
            customerList.add(new Customer(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getDouble(4)
            ));


        return customerList;


    }

    @Override
    public Integer getCount() {
        return 0;
    }


}
