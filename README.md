# 🔗 URL Shortener Service

A simple and scalable **URL Shortener** built using **Spring Boot**, **JPA**, and **Base62 encoding**.  
Supports URL expiration, soft delete, and is designed to be easily extended with **Redis caching**.

---

## 🚀 Features

- Generate short URLs using Base62 encoding
- Redirect short URLs to original long URLs
- URL expiration support (TTL-based)
- Soft delete using `isActive` flag
- Clean REST API design
- Production-ready layered architecture
- Easy Redis integration (planned)

---

## 🛠 Tech Stack

- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **Hibernate**
- **H2 / MySQL** (configurable)
- **Maven**
- **Lombok**

---

## 📐 High-Level Design

- **Controller**: Handles HTTP requests and responses
- **Service**: Business logic (encoding, expiry, validation)
- **Repository**: JPA-based DB access
- **Database**: Stores URL mappings with TTL & active status

---

## 📌 API Endpoints

### ➤ Generate Short URL

POST /short-url?url={longUrl}

**Response**

200 OK
<short-url>

---

### ➤ Redirect to Long URL

GET /{shortUrl}

**Responses**
- `302 FOUND` → Redirects to original URL
- `404 NOT FOUND` → URL not found
- `410 GONE` → URL expired

---

## ⏳ URL Expiration Logic

- TTL is configurable via system property:
- TTL=7
- Default TTL is applied if not provided
- Expiry is checked during redirection


##🧠 Encoding Strategy

- Uses Base62 encoding
- Database ID → Base62 → Short URL
- Ensures:
    - Short URLs
    - No collisions
    - Fast lookup

##🔮 Future Enhancements

- Redis caching for faster redirects
- Rate limiting
- Custom aliases
- Analytics (click count, geo info)
- Kafka-based async logging

##▶️ Running the Application

mvn clean install
mvn spring-boot:run

App runs on : http://localhost:8080

##👨‍💻 Author

Digamber Singh
Backend Developer | Java | Spring Boot

⭐ If you like this project

Give it a ⭐ on GitHub — it really helps!
  

