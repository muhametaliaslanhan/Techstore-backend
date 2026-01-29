# 🏪 Techstore - Backend API

Bu proje, **Java** ve **Spring Boot** kullanılarak geliştirilmiş, katmanlı mimariye (Layered Architecture) sahip bir e-ticaret yönetim sistemidir.

## 🛠️ Teknik Özellikler
- **Backend:** Java 17 & Spring Boot 3.x
- **Veritabanı:** PostgreSQL (H2 Database development ortamı için konfigüre edilmiştir)
- **Mimari:** Controller, Service, Repository ve Entity katmanlarından oluşur.
- **Bağımlılık Yönetimi:** Maven

## ✨ Öne Çıkan Fonksiyonlar
- **Ürün Yönetimi:** Ürünlerin eklenmesi, güncellenmesi ve listelenmesi için REST API uç noktaları.
- **Otomatik Veri Oluşturma:** `DataSeeder` sınıfı ile uygulama başladığında otomatik test verileri yüklenir.
- **Hata Yönetimi:** `GlobalExceptionHandler` ile merkezi ve tutarlı hata mesajları sağlanır.

## 🚀 Başlatma
1. Projeyi klonlayın: `git clone https://github.com/muhametaliaslanhan/Techstore-backend.git`
2. `mvn clean install` komutuyla bağımlılıkları yükleyin.
3. Uygulamayı çalıştırın.
