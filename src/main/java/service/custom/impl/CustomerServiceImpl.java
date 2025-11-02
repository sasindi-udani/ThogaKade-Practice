package service.custom.impl;

import model.Customer;
import repository.RepositoryFactory;
import repository.custom.CustomerRepository;
import repository.custom.impl.CustomerRepositoryImpl;
import service.custom.CustomerService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    CustomerRepository repository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.CUSTOMER);
    @Override
    public boolean addCustomer(Customer customer) throws SQLException {
       return repository.save(customer);
    }

    @Override
    public boolean updateCustomer(Customer customer) {
        return false;
    }

    @Override
    public boolean deleteCustomer(String id) {
        return false;
    }

    @Override
    public Customer searchCustomerById(String id) throws SQLException {
        return repository.searchById(id);
    }

    @Override
    public List<Customer> searchCustomerByName(String name) {
        return List.of();
    }

    @Override
    public List<Customer> getAll() throws SQLException {
        return repository.getAll();
    }

    @Override
    public List<String> getCustomerIds() throws SQLException {
        List<Customer> all = getAll();
        ArrayList<String> customerIdList = new ArrayList<>();
        all.forEach(customer -> customerIdList.add(customer.getId()));
        return customerIdList;
    }
}
