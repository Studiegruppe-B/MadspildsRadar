package util;

import main.*;

import java.sql.Connection;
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
        String insert = "INSERT INTO ShoppingList (product_ean, quantity) VALUES (?, ?)";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            Connection connection = connector.getConnection();
            // Database ændringerne samles i én "transaktion/overførsel". Autocommit er false, så man kan lave rollback
            connection.setAutoCommit(false);
            try (PreparedStatement delete = connection.prepareStatement("DELETE FROM ShoppingList");
                 PreparedStatement save = connection.prepareStatement(insert)) {
                delete.executeUpdate();
                for (Map.Entry<ShoppingListEntry, Integer> entry : shoppingList.getEntries().entrySet()) {
                    // Indsæt produktets EAN og antal
                    save.setString(1, entry.getKey().getProduct().getEan());
                    save.setInt(2, entry.getValue());
                    save.executeUpdate();
                }
                // "godkender" alle ændringer samlet
                connection.commit();
            } catch (SQLException | RuntimeException e) {
                // Fortryd ændringerne ved fejl
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not save shopping list", e);
        }
    }

    public void savePriceObservation(String productEan, PriceObservation observation) {
        String statement = "INSERT INTO PriceObservations (product_ean, price, observed_at, store_id, store_name) VALUES (?, ?, ?, ?, ?)";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement)) {
                ps.setString(1, productEan);
                ps.setDouble(2, observation.getPrice());
                ps.setString(3, observation.getObservedAt());
                ps.setString(4, observation.getStoreId());
                ps.setString(5, observation.getStoreName());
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
              SELECT p.product_ean, p.description, p.image_url, o.price, o.observed_at, o.store_id, o.store_name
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
                        product.getPriceHistory().record(new PriceObservation(price, rs.getString("observed_at"), rs.getString("store_id"), rs.getString("store_name")));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not load products", e);
        }
        return products;
    }

    @Override
    public ShoppingList loadShoppingList(Map<String, Product> products) {
        ShoppingList shoppingList = new ShoppingList();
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

    @Override
    public void saveWatchList(WatchList watchList) {
        String insert = "INSERT INTO WatchList (product_ean) VALUES (?)";
        String remove = "DELETE FROM WatchList";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);
            Connection connection = connector.getConnection();
            connection.setAutoCommit(false);

            try (PreparedStatement delete = connection.prepareStatement(remove);
                 PreparedStatement save = connection.prepareStatement(insert)) {

                delete.executeUpdate();

                for (String ean : watchList.getEntries().keySet()) {
                    save.setString(1, ean);
                    save.executeUpdate();
                }

                connection.commit();

            } catch (SQLException | RuntimeException e) {
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not save watchlist", e);
        }
    }
    @Override
    public WatchList loadWatchList(Map<String, Product> products) {
        WatchList watchList = new WatchList();

        String statement = "SELECT product_ean FROM WatchList";

        try (DBConnector connector = new DBConnector()) {
            connector.connect(DATABASE_URL);

            try (PreparedStatement ps = connector.getConnection().prepareStatement(statement);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String ean = rs.getString("product_ean");
                    Product product = products.get(ean);

                    watchList.add(product);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not load watchlist", e);
        }

        return watchList;
    }


}
