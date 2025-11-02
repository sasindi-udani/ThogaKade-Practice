package repository.custom;

import model.Book;
import model.Customer;
import repository.CrudRepository;
import repository.SuperRepository;

import java.util.List;

public interface CustomerRepository extends CrudRepository<Customer,String> {
}
