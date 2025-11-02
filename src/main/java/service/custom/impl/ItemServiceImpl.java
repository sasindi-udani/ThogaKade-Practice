package service.custom.impl;

import model.Item;
import repository.RepositoryFactory;
import repository.SuperRepository;
import repository.custom.ItemRepository;
import service.custom.ItemService;
import util.RepositoryType;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemServiceImpl implements ItemService {


    ItemRepository itemRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.ITEM);

    @Override
    public boolean addItem(Item item) throws SQLException {
        return itemRepository.save(item);
    }

    @Override
    public boolean updateItem(Item item) {
        return itemRepository.update(item);
    }

    @Override
    public boolean deleteItemById(String id) {
        return itemRepository.delete(id);
    }

    @Override
    public Item searchById(String id) throws SQLException {
        return itemRepository.searchById(id);
    }

    @Override
    public List<Item> getAll() throws SQLException {
        return itemRepository.getAll();
    }

    @Override
    public List<String> getAllItemIds() throws SQLException {
        List<Item> all = getAll();
        ArrayList<String> itemIdList = new ArrayList<>();

        all.forEach(item -> {
            itemIdList.add(item.getCode());
        });
        return itemIdList;
    }
}
