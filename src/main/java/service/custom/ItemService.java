package service.custom;

import model.Item;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface ItemService extends SuperService {
    boolean addItem(Item item) throws SQLException;
    boolean updateItem(Item item);
    boolean deleteItemById(String id);
    Item searchById(String id) throws SQLException;
    List<Item> getAll() throws SQLException;
    List<String> getAllItemIds() throws SQLException;
}
