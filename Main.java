public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();


        Product p1 = new Product(101, "Laptop", "Electronics", 55000, 10);
        Product p2 = new Product(102, "Mouse", "Accessories", 500, 3);
        Product p3 = new Product(103, "Keyboard", "Accessories", 1200, 8);
        Product p4 = new Product(104, "Headphones", "Electronics", 2000, 2);


        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);
        dao.addProduct(p4);

        dao.viewProducts();
        dao.searchProduct(102);

    
        dao.updateProduct(101, 60000, 15);

    
        dao.displayLowStock();

        dao.deleteProduct(103);
        dao.viewProducts();
    }
}
