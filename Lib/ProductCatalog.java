package Lib;
import java.util.ArrayList;

public class ProductCatalog {
    ArrayList<Product> products;

    public ProductCatalog() {
        products = new ArrayList<>();
        CheckRep();
    }

    private void CheckRep() {
        for (Product product : products) {
            if (product == null) {
                throw new IllegalStateException("Product in catalog cannot be null");
            }
        }
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {
                if (products.get(i).equals(products.get(j))) {
                    throw new IllegalStateException("Duplicate product found in catalog");
                }
            }
        }
    }
    public void addProduct(Product product) {
        products.add(product);
        CheckRep();
    }

    public Product findById(String productId) {
        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null; // or throw an exception if not found
    }
}