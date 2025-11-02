package repository.custom;

import model.Book;
import model.Item;
import repository.CrudRepository;

public interface ItemRepository extends CrudRepository<Item,String> {
}
