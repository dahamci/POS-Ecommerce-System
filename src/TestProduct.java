import dao.ProductDAO;
import model.Product;
import java.util.List;

public class TestProduct {
    public static void main(String[] args) {

        Product p = new Product("Pen", 10, 50.00);

        ProductDAO dao = new ProductDAO();
        dao.addProduct(p);

        List<Product> products = dao.getAllProducts();

        for (int i = 0; i < products.size(); i++) {
             p = products.get(i);
            System.out.println(p);
            System.out.println("------------");
        }
    }
}
