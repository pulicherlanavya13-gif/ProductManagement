public interface ProductOperations {

    void addProduct(Product p);

    void viewProducts();

    void searchProduct(int productId);

    void updateProduct(int productId, double price, int stockQuantity);

    void deleteProduct(int productId);

    void displayLowStock();
}