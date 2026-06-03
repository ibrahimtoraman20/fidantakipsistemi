# 🌱 Fidan Takip Sistemi (Spring Boot REST API)

Bu proje, orman fidanlıklarındaki fidanların tür, yaş, lokasyon ve sağlık durumlarını kayıt altına almak, takip etmek ve yönetmek amacıyla geliştirilmiş tam teşekküllü bir **Spring Boot REST API** ve **Single Page Application (SPA)** projesidir. 

Proje, güvenli bir şekilde veri manipülasyonu (CRUD) yapılmasını sağlarken, rol bazlı yetkilendirme (Role-Based Access Control) ile kullanıcı işlemlerini kontrol altında tutar.

## 🚀 Kullanılan Teknolojiler

* **Backend:** Java 17, Spring Boot 3
* **Veritabanı:** H2 Database (In-Memory)
* **ORM:** Spring Data JPA (Hibernate)
* **Güvenlik:** Spring Security (Basic Authentication)
* **Veri Doğrulama:** Spring Boot Validation (`@Valid`, `@NotBlank`, vb.)
* **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)
* **Mimari:** Katmanlı Mimari (Controller, Service, Repository, Entity, DTO, Exception)

## ✨ Öne Çıkan Özellikler

* **Rol Bazlı Erişim (Security):** Sistemde `ADMIN` ve `USER` olmak üzere iki rol bulunur. Sadece yetkili (Admin) kullanıcılar veri ekleme, silme ve güncelleme (POST, PUT, DELETE) yapabilir. Standart kullanıcılar (User) sadece verileri listeleyebilir (GET).
* **Global Hata Yönetimi (Exception Handling):** Kurallara uymayan hatalı veri girişlerinde sistemin çökmesi engellenmiş ve `@RestControllerAdvice` kullanılarak kullanıcıya özel, temiz JSON hata mesajları döndürülmüştür.
* **Transaction Yönetimi:** Hata anında (Exception) veritabanına eksik veri yazılmasını önlemek için `@Transactional` anotasyonu ile otomatik Rollback mekanizması kurulmuştur.
* **Dinamik Web Arayüzü:** REST API üzerine inşa edilmiş, sayfa yenilenmeden çalışan kullanıcı dostu bir arayüz entegre edilmiştir.

## 🛠️ Kurulum ve Çalıştırma Rehberi

Projeyi kendi bilgisayarınıza indirip çalıştırmak için aşağıdaki adımları izleyebilirsiniz:

### 1. Projeyi İndirin
Terminal veya komut satırını açarak projeyi klonlayın:
```bash
git clone [https://github.com/ibrahimtoraman20/fidantakipsistemi.git](https://github.com/ibrahimtoraman20/fidantakipsistemi.git)
