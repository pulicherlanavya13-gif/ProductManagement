import java.sql.*;

public class ProductDAO implements ProductOperations {

    @Override
    public void addProduct(Product p) {

        String query = "INSERT INTO products VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }

    @Override
    public void viewProducts() {

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Products ---");

            while (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("View Error: " + e.getMessage());
        }
    }

    @Override
    public void searchProduct(int productId) {

        String query = "SELECT * FROM products WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nProduct Details:");
                    System.out.println("Product ID: " + rs.getInt("productId"));
                    System.out.println("Name: " + rs.getString("productName"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Stock: " + rs.getInt("stockQuantity"));

                } else {
                    System.out.println("Product not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }

    @Override
    public void updateProduct(int productId, double price, int stockQuantity) {

        String query = "UPDATE products SET price=?, stockQuantity=? WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, price);
            ps.setInt(2, stockQuantity);
            ps.setInt(3, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    @Override
    public void deleteProduct(int productId) {

        String query = "DELETE FROM products WHERE productId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    @Override
    public void displayLowStock() {

        String query = "SELECT * FROM products WHERE stockQuantity <= 5";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Low Stock Products (5 or less) ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));
                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No low-stock products!");
            }

        } catch (SQLException e) {
            System.out.println("Low Stock Error: " + e.getMessage());
        }
    }
}
