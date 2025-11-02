package repository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface CrudRepository<T,ID> extends SuperRepository{
    boolean save(T t) throws SQLException;
    boolean update(T t);
    boolean delete(ID id);
    T searchById(ID id) throws SQLException;
    List<T> getAll() throws SQLException;
    Integer getCount();
}

//int [] ar = new int[10];






//int [] ar2 = new int[11];
//ar2=ar

//new ArrayList<Intiger>();


//
//public interface CrudRepository<Customer,String> {
//    boolean save(Customer t);
//    boolean update(Customer t);
//    boolean delete(String id);
//    Customer searchById(String id);
//    List<Customer> getAll();
//    Integer getCount();
//}




//public interface CrudRepository<Item,Integer> {
//    boolean save(Item t);
//    boolean update(Item t);
//    boolean delete(Integer id);
//    Item searchById(Integer id);
//    List<Item> getAll();
//    Integer getCount();
//}
