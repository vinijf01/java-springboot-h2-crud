# Learn Spring Boot - Project Latihan

Sebuah project latihan untuk mempelajari **Spring Boot**, **Unit Testing**, dan **Debugging** di IntelliJ IDEA.

## 🎯 Tujuan Pembelajaran

Project ini dirancang untuk mempelajari:
- Dasar-dasar **Spring Boot** dan arsitektur *layered architecture*
- Integrasi dengan **H2 Database** (embedded)
- Pembuatan **REST API sederhana**
- **Unit Testing** dengan JUnit 5 dan Mockito
- Teknik debugging efektif di IntelliJ IDEA
- Penggunaan **Lombok** untuk mengurangi *boilerplate code*

## 🛠️ Teknologi yang Digunakan

- **Java 21** – Bahasa pemrograman
- **Spring Boot 3.5.5** – Framework utama
- **H2 Database** – Database embedded
- **Lombok** – Mengurangi *boilerplate code*
- **JUnit 5** – Testing framework
- **Mockito** – Mocking framework
- **Maven** – Build tool & dependency management
- **IntelliJ IDEA** – IDE untuk development & debugging

## 📁 Struktur Project

```
src/
├── main/
│   ├── java/
│   │   └── com/example/
│   │       ├── Main.java                # Main application class
│   │       ├── model/Buku.java          # Entity class
│   │       ├── repository/BukuRepository.java # Repository interface
│   │       ├── service/BukuService.java # Service layer
│   │       └── controller/BukuController.java # REST Controller
│   └── resources/
│       └── application.properties       # Configuration file
└── test/
    └── java/com/example/service/
        └── BukuServiceTest.java         # Unit tests
```

## 🚀 Cara Menjalankan Aplikasi

### Prerequisites
- **JDK 21** terinstall
- **IntelliJ IDEA** (disarankan)
- **Maven** terinstall

### Langkah-langkah
1. **Clone project**
   ```bash
   git clone <repository-url>
   cd learn-spring-boot
   ```

2. **Buka di IntelliJ IDEA**  
   - `File → Open → Pilih folder project`

3. **Enable Annotation Processing (untuk Lombok)**  
   - `File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors`
   - Centang `Enable annotation processing`

4. **Jalankan aplikasi**  
   - Cari file `Main.java`
   - Klik ikon Run (▶️) atau klik kanan → `Run 'Main.main()'`

5. **Akses aplikasi**  
   - REST API: [http://localhost:8080/api/buku](http://localhost:8080/api/buku)
   - H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
     - JDBC URL: `jdbc:h2:~/learnSpringbootDB`  
     - Username: `sa`  
     - Password: *(kosongkan)*

## 📋 API Endpoints

| Method | Endpoint        | Deskripsi                |
|--------|----------------|--------------------------|
| GET    | `/api/buku`    | Mendapatkan semua buku   |
| GET    | `/api/buku/{id}` | Mendapatkan buku by ID |
| POST   | `/api/buku`    | Membuat buku baru        |
| DELETE | `/api/buku/{id}` | Menghapus buku by ID   |

## 🧪 Testing

### Menjalankan Unit Tests
1. Buka class `BukuServiceTest.java`
2. Jalankan semua test → Klik ikon Run (▶️)
3. Jalankan test tertentu → Klik ikon Run (▶️) di sebelah method
4. Debug test → Klik ikon Debug (🐞)

### Test Cases yang Tersedia
- `testGetAllBuku()` – Test mendapatkan semua buku
- `testGetBukuById_Found()` – Test buku yang ada
- `testGetBukuById_NotFound()` – Test buku yang tidak ada
- `testSaveBuku()` – Test menyimpan buku
- `testDeleteBuku()` – Test menghapus buku

## 🐛 Debugging di IntelliJ

### Shortcut Penting
| Shortcut     | Fungsi             |
|--------------|--------------------|
| `F8`         | Step Over          |
| `F7`         | Step Into          |
| `Shift+F8`   | Step Out           |
| `F9`         | Resume Program     |
| `Alt+F8`     | Evaluate Expression|
| `Ctrl+F8`    | Toggle Breakpoint  |

### Breakpoint Types
- **Line Breakpoint** – Hentikan eksekusi di baris tertentu
- **Conditional Breakpoint** – Hanya berhenti jika kondisi terpenuhi (contoh: `id == 1L`)
- **Method Breakpoint** – Hentikan saat method dipanggil

## ⚙️ Konfigurasi Database

Database H2 disimpan di home directory user:
- **Path:** `~/learnSpringbootDB.mv.db`
- **JDBC URL:** `jdbc:h2:~/learnSpringbootDB`
- **Mode:** Embedded, auto-create tables

`application.properties`:
```properties
spring.datasource.url=jdbc:h2:~/learnSpringbootDB
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

## 📝 Best Practices yang Diimplementasi
- **Layered Architecture** → Controller → Service → Repository
- **Dependency Injection** → Constructor Injection
- **Unit Testing** → Isolated test dengan mocking
- **Proper Packaging** → Struktur package yang rapi
- **Configuration Management** → Menggunakan `application.properties`

## 🎓 Yang Telah Dipelajari
- **Spring Boot** → REST API, JPA, Dependency Injection, Auto-configuration
- **Testing** → JUnit 5, Mockito, AAA pattern (Arrange-Act-Assert)
- **Debugging** → Breakpoints

## 🔧 Troubleshooting
- **Application failed to start** → Pastikan port 8080 tidak digunakan, cek koneksi DB
- **Lombok not working** → Enable annotation processing & restart IDE
- **Tests failing** → Pastikan import benar & mock behavior disetup dengan benar

Tips Development:
- Gunakan H2 Console untuk verifikasi database
- `spring.jpa.show-sql=true` untuk melihat SQL yang digenerate
- Gunakan debugger, bukan `System.out.println()`

## 📚 Next Steps
- Validation → Input validation dengan `@Valid`
- Exception Handling → Global handler dengan `@ControllerAdvice`
- DTO Pattern → Pemisahan layer dengan DTO
- Database Migration → Gunakan Liquibase / Flyway
- Integration Testing → Dengan embedded database
- Security → Spring Security untuk authentication & authorization

---

## 👨‍💻 Author
Dibuat sebagai bahan latihan untuk menguasai **Spring Boot**, **Unit Testing**, dan **Debugging**.
