package com.techstore.api.config;

import com.techstore.api.entities.Product;
import com.techstore.api.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {



        if (productRepository.count() == 0) {

            List<Product> urunler = Arrays.asList(
                    createProduct("Gaming Laptop", "Canavar gibi makine", 45000, 5, "laptop.jpg"),
                    createProduct("Mekanik Klavye", "RGB Işıklı Blue Switch", 1500, 20, "klavye.jpg"),
                    createProduct("Oyuncu Mouse", "12000 DPI Hassasiyet", 800, 50, "mouse.jpg"),
                    createProduct("Dev Monitor", "144Hz Kavisli Ekran", 7500, 10, "monitor.jpg"),
                    createProduct("Oyuncu Koltuğu", "Bel destekli rahat koltuk", 5000, 7, "koltuk.jpg")
            );

            productRepository.saveAll(urunler);
            System.out.println("--- DEPO FULENDİ! ÜRÜNLER YÜKLENDİ ---");
        }
    }


    private Product createProduct(String name, String desc, double price, int stock, String img) {
        Product p = new Product();
        p.setName(name);
        p.setDescription(desc);
        p.setPrice(BigDecimal.valueOf(price));
        p.setStockQuantity(stock);
        p.setImageUrl(img);
        return p;
    }
}