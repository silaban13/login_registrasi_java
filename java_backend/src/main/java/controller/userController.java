package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.UserService;
import model.User;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class userController implements HttpHandler {
    private final UserService userService = new UserService();
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        applyCors(exchange);
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return;
        }
        sendResponse(exchange, 200,
        "{\"message\":\"Endpoint utama, gunakan /register atau /login\"}");
    }

    static String getValue(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int start = json.indexOf(pattern) + pattern.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    static void applyCors(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
    }

    static void sendResponse(HttpExchange exchange, int status, String body) throws IOException {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    public static class RegisterController implements HttpHandler {
        private final UserService userService = new UserService();
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            applyCors(exchange);
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            } try {
                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                User user = userService.parseUserFromJson(body);
                userService.createUser(user);

                sendResponse(exchange, 201,
                "{\"status\":\"success\",\"message\":\"User berhasil terdaftar\"}");

            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, 500,
                    "{\"status\":\"error\",\"message\":\"" + e.getMessage() + "\"}");
            }
        }
    }

    public static class LoginController implements HttpHandler {
        private final UserService userService = new UserService();
        @Override
        public void handle(HttpExchange exchange) throws IOException {
           applyCors(exchange);
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
                return;
            }

            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            } try {
                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );
                boolean success = userService.login(body);
                String resp = success
                    ? "{\"status\":\"success\",\"message\":\"Login berhasil\"}"
                    : "{\"status\":\"error\",\"message\":\"Email atau password salah\"}";

                userController.sendResponse(exchange, 200, resp);
            } catch (Exception e) {
                userController.sendResponse(
                    exchange,
                    500,
                    "{\"status\":\"error\",\"message\":\"Server error\"}"
                );
            }
        }
    }

}

