package controller;

import model.Product;
import storage.FileStorage;

import java.util.List;

public class ProductController {

    private static final String FILE_NAME = "products.dat";
    private List<Product> products;

    public ProductController() {
        products = FileStorage.load(FILE_NAME);
    }

    public void add(Product p) {
        products.add(p);
        FileStorage.save(FILE_NAME, products);
    }

    public void delete(int id) {
        products.removeIf(p -> p.getId() == id);
        FileStorage.save(FILE_NAME, products);
    }

    public List<Product> getAll() {
        return products;
    }
}
