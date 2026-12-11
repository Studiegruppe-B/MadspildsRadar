package util;

import main.PriceObservation;
import main.Product;
import main.ShoppingList;
import main.ShoppingListEntry;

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
         String statement = "INSERT INTO ShoppingList (product_ean, quantity) VALUES (?,?) " +
                 "ON CONFLICT(product_ean) DO UPDATE SET quantity = excluded.quantity";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement)) {
                for (Map.Entry<ShoppingListEntry, Integer> entry : shoppingList.getEntries().entrySet()){
                    ps.setString(1, entry.getKey().getProduct().getEan());
                    ps.setInt(2, entry.getValue());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not save shoppinglist" , e);
        }
    }

    public void savePriceObservation(String productEan, PriceObservation observation) {
        String statement = "INSERT INTO PriceObservations (product_ean, price, observed_at, store_id) VALUES (?, ?, ?, ?)";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement)) {
                ps.setString(1, productEan);
                ps.setDouble(2, observation.getPrice());
                ps.setString(3, observation.getObservedAt());
                ps.setString(4, observation.getStoreId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not save price observation for " + productEan, e);
        }
    }

    @Override
    public Map<String, Product> loadProducts() {
        Map<String, Product> products = new HashMap<>();
        String statement = """
              SELECT p.product_ean, p.description, p.image_url, o.price, o.observed_at, o.store_id
              FROM Products p
              LEFT JOIN PriceObservations o ON o.product_ean = p.product_ean
              ORDER BY p.product_ean, o.observed_at
             """;

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String ean = rs.getString("product_ean");
                    Product product = products.computeIfAbsent(ean, e -> {
                        try {
                            return new Product(e, rs.getString("description"), rs.getString("image_url"));
                        } catch (SQLException ex) {
                            throw new RuntimeException(ex);
                        }
                    });

                    double price = rs.getDouble("price");
                    if (!rs.wasNull()) {
                        product.getPriceHistory().record(new PriceObservation(price, rs.getString("observed_at"), rs.getString("store_id")));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not load products", e);
        }
        return products;
    }

    @Override
    public ShoppingList loadShoppingList() {
        ShoppingList shoppingList = new ShoppingList();
        Map<String, Product> products = loadProducts();
        String statement = "SELECT product_ean, quantity FROM ShoppingList";

        try (DBConnector connector = new DBConnector()){
            connector.connect(DATABASE_URL);

            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement);
                 ResultSet rs = ps.executeQuery()){
                 while (rs.next()){
                     String ean = rs.getString("product_ean");
                     Product product = products.get(ean);

                     if (product == null) {
                         throw new IllegalStateException("Product missing from Products: " + ean);
                     }
                     
                     ShoppingListEntry entry = new ShoppingListEntry(product);
                     int quantity = rs.getInt("quantity");

                     for (int i=0; i<quantity;i++){
                            shoppingList.add(entry);
                     }
                 }
            }
        } catch(SQLException e){
                throw new RuntimeException("loadShoppinglist failed",e);
        }
        return shoppingList;
    }

}




