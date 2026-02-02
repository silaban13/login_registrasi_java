## 📦 Menjalankan Aplikasi
1️⃣ Menjalankan aplikasi menggunakan Maven (disarankan)

Perintah berikut digunakan untuk membersihkan build lama, membangun ulang project, dan menjalankan server:

```bash 
mvn clean
mvn package
mvn exec:java -Dexec.mainClass=Main

``` 

Jika berhasil, server akan berjalan di:
```bash 
http://localhost:8080
```

2️⃣ Menjalankan aplikasi menggunakan javac (untuk debugging)

Perintah di bawah ini digunakan untuk meng-compile seluruh source code secara manual dan melihat error secara keseluruhan.
Biasanya dipakai saat terjadi error compile yang sulit dilacak lewat Maven.

⚠️ Jalankan perintah ini dari root project
```bash 
javac -d target/classes `
src\main\java\config\*.java `
src\main\java\model\*.java `
src\main\java\repository\*.java `
src\main\java\service\*.java `
src\main\java\controller\userController.java `
src\main\java\Main.java
```

Jika tidak ada error, maka file .class akan terbentuk di folder:
```bash 
target/classes
```

## Endpoint API
```bash 
| Method | Endpoint    | Deskripsi                 |
| ------ | ----------- | ------------------------- |
| POST   | `/register` | Registrasi user baru      |
| POST   | `/login`    | Login user                |
| GET    | `/users`    | Endpoint utama (info API) |
```

## Arsitektur Project

Project ini menggunakan konsep MVC (Model–View–Controller) tanpa framework:
```bash 
src/main/java
│
├── config        → Konfigurasi database (MySQL)
├── model         → Entity / Model (User)
├── repository    → Query database
├── service       → Business logic
├── controller    → HTTP handler (routing & request handling)
└── Main.java     → Entry point & server starter
```

## Teknologi yang Digunakan

Java 17+

com.sun.net.httpserver.HttpServer

MySQL

Maven

JDBC (mysql-connector)

