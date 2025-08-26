package com.tap.dao;

import java.util.List;
import com.tap.model.menu;

public interface menudao {
    void addMenu(menu menu);
    void updateMenu(menu menu);
    void deleteMenu(int id);
    menu getmenu(int id);
    List<menu> getAllMenus(int restaurantId); // ✅ Matches implementation
}
