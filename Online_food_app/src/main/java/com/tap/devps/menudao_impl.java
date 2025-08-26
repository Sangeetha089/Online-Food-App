package com.tap.devps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.menudao;
import com.tap.model.menu;
import com.tap.util.DBconnection;

public class menudao_impl implements menudao {

    // SQL Queries
    private static final String INSERT =
        "INSERT INTO menu(`menuId`, `restaurantId`, `itemName`, `description`, `price`, `ratings`, `isAvailable`, `imagePath`) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String GET_MENU =
        "SELECT * FROM `menu` WHERE `menuId` = ?";
    private static final String UPDATE =
        "UPDATE `menu` SET `itemName` = ?, `description` = ?, `price` = ?, `ratings` = ?, `isAvailable` = ?, `imagePath` = ? " +
        "WHERE `menuId` = ?";
    private static final String GET_ALL =
        "SELECT * FROM `menu` WHERE `restaurantId` = ?";
    private static final String DELETE =
        "DELETE FROM `menu` WHERE `menuId` = ?";

    @Override
    public void addMenu(menu menu) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setInt(1, menu.getMenuID());
            ps.setInt(2, menu.getRestaurantID());
            ps.setString(3, menu.getItemName());
            ps.setString(4, menu.getDescription());
            ps.setInt(5, menu.getPrice());
            ps.setInt(6, menu.getRating());
            ps.setString(7, menu.getIsAvailable());
            ps.setString(8, menu.getImagePath());

            int res = ps.executeUpdate();
            System.out.println("Rows inserted: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMenu(menu menu) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {

            ps.setString(1, menu.getItemName());
            ps.setString(2, menu.getDescription());
            ps.setInt(3, menu.getPrice());
            ps.setInt(4, menu.getRating());
            ps.setString(5, menu.getIsAvailable());
            ps.setString(6, menu.getImagePath());
            ps.setInt(7, menu.getMenuID());

            int res = ps.executeUpdate();
            System.out.println("Rows updated: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMenu(int id) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, id);
            int res = ps.executeUpdate();
            System.out.println("Rows deleted: " + res);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public menu getmenu(int id) {
        menu menu = null;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_MENU)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                menu = new menu(
                    rs.getInt("menuId"),
                    rs.getInt("restaurantId"),
                    rs.getString("itemName"),
                    rs.getString("description"),
                    rs.getInt("price"),
                    rs.getInt("ratings"),
                    rs.getString("isAvailable"),
                    rs.getString("imagePath")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menu;
    }

    @Override
    public List<menu> getAllMenus(int restaurantId) {
        List<menu> list = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL)) {

            ps.setInt(1, restaurantId); // ✅ Correct variable name
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new menu(
                    rs.getInt("menuId"),
                    rs.getInt("restaurantId"),
                    rs.getString("itemName"),
                    rs.getString("description"),
                    rs.getInt("price"),
                    rs.getInt("ratings"),
                    rs.getString("isAvailable"),
                    rs.getString("imagePath")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
