package util;

import main.Product;
import main.ShoppingList;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class SQLRepository implements DataRepository {
    public static final String DATABASE_URL = "jdbc:sqlite:ProductRepository.sqlite";

    @Override
    public void saveProduct(Product product) {
        String statement = "INSERT OR REPLACE INTO Products (product_ean, image_url, description) VALUES (?, ?, ?) ";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement)) {
                ps.setString(1, product.getEan());
                ps.setString(2, product.getImageUrl());
                ps.setString(3, product.getDescription());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not save product", e);
        }
    }

    @Override
    public void saveShoppingList(ShoppingList shoppingList) {

    }

    @Override
    public Map<String, Product> loadProducts() {
        Map<String, Product> products = new HashMap<>();
        String statement = "SELECT * FROM Products;"; // SQL statement

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    String ean = rs.getString("product_ean");
                    products.put(ean, new Product(ean, rs.getString("description"), rs.getString("image_url")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not load products", e);
        }
        return products;
    }

    @Override
    public ShoppingList loadShoppingList() {
        return null;
    }
}
