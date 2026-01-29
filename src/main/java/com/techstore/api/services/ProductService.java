package com.techstore.api.services;
import com.techstore.api.entities.Product;
import com.techstore.api.repositories.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository=productRepository;
    }
    public List<Product> getAllProducts()

    {
        return productRepository.findAll(Sort.by(Sort.Direction.ASC,"id"));
    }
    public Product saveProduct(Product product)
    {
        if(product.getPrice().doubleValue()<0)
        {
            throw new RuntimeException("Fiyat negatif olamaz.");
        }
        else if(product.getDescription().length()>100)
        {
            throw new RuntimeException("Ne satiyon sanki bilader o kadar aciklamayi kim okuyacak...");
        }

        return productRepository.save(product);
    }
    public List<Product> searchProducts(String keyword)
    {
        return productRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword,keyword);
    }

    public Product updateProduct(long id,Product yeniBilgiler)
    {
        Product mevcutUrun = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı ID: " + id));
        mevcutUrun.setName(yeniBilgiler.getName());
        mevcutUrun.setPrice(yeniBilgiler.getPrice());
        mevcutUrun.setDescription(yeniBilgiler.getDescription());
        mevcutUrun.setStockQuantity(yeniBilgiler.getStockQuantity());
        mevcutUrun.setImageUrl(yeniBilgiler.getImageUrl());
        return productRepository.save(mevcutUrun);
    }

    public void deleteProduct(Long id)
    {
        productRepository.deleteById(id);
    }


}
