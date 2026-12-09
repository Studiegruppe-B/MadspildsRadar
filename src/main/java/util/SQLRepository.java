package util;

import main.PriceObservation;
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
        String statement = """
              SELECT p.product_ean, p.description, p.image_url, o.price, o.observed_at                                                                                                                  \s
              FROM Products p                                                                                                                                                                           \s
              LEFT JOIN PriceObservations o ON o.product_ean = p.product_ean                                                                                                                            \s
              ORDER BY p.product_ean, o.observed_at                                                                                                                                                     \s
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
                        product.getPriceHistory().record(new PriceObservation(price, rs.getString("observed_at")));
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
        return null;
    }
}
