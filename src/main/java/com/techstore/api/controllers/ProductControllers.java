package com.techstore.api.controllers;
import com.techstore.api.entities.Product;
import com.techstore.api.repositories.ProductRepository;
import com.techstore.api.services.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")

public class ProductControllers
{
    private final ProductService productService;
    public ProductControllers(ProductService productService)
    {
        this.productService = productService;
    }
    @GetMapping public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }
    @PostMapping public Product createProduct(@RequestBody Product product)

    {
        return productService.saveProduct(product);
    }
    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String keyword)
    {
        return productService.searchProducts(keyword);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product)
    {
        return productService.updateProduct(id, product);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id)
    {
        productService.deleteProduct(id);
        return "urun basarili bir sekilde silindi id:"+id;
    }

}
