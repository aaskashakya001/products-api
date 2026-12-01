package uk.ac.westminster.products_api;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class ProductService {
    private List<Product> products =new ArrayList<>();
    private Long nextId = 1L;
    public ProductService() {
        products.add(new DigitalProduct(
                nextId++, "Clean Code (E-book)", 29.99,
                "/downloads/clean-code.pdf", 4.2));
        products.add(new PhysicalProduct(
                nextId++, "27-inch Monitor", 249.99,
                5.4, "61cm x 41cm x 18cm"));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id){
        return products.stream() .filter(p->p.getId().equals(id)) .findFirst() .orElseThrow(()->new ProductNotFoundException(id));
    }

    public Product addProduct(Product product){
        if(product.getPrice() <=0){
            throw new InvalidProductException("Price must be greater than 0");
        }
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(Long id){
        boolean removed= products.removeIf(p->p.getId().equals(id));
        if(!removed){
            throw new ProductNotFoundException(id);
        }
    }

    public List<Product> findByName(String name){
        return products.stream()
                .filter(p->p.getName().contains(name))
                .toList();
    }

    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();

        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}
