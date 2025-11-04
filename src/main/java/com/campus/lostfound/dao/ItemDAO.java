package com.campus.lostfound.dao;
import com.campus.lostfound.models.Item;
import java.util.List;

public interface ItemDAO {
    void addItem(Item item);
    List<Item> getAllItems();
    List<Item> searchItems(String keyword);
    void deleteItem(int itemId); // For Swing admin panel
}