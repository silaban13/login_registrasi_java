import com.sun.net.httpserver.HttpServer;
import controller.userController;

import java.net.InetSocketAddress;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            // Map untuk menyimpan route → method
            Map<String, String> routes = new LinkedHashMap<>();

            // Daftar endpoint
            server.createContext("/users", new userController());
            routes.put("/users", "GET, POST");

            server.createContext("/register", new userController.RegisterController());
            routes.put("/register", "POST");

            server.createContext("/login", new userController.LoginController());
            routes.put("/login", "POST");

            // Start server
            server.start();

            // Tampilkan daftar route
            System.out.println("=== ROUTE LIST ===");
            routes.forEach((path, method) -> System.out.println(method + "  " + path));

            System.out.println(">>> Server jalan di http://localhost:8080");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
