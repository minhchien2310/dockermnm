import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception {
        String host = System.getenv().getOrDefault("DB_HOST", "mysql-java");
        String db   = System.getenv().getOrDefault("DB_NAME", "java_db_mnm");
        String user = System.getenv().getOrDefault("DB_USER", "java_test");
        String pass = System.getenv().getOrDefault("DB_PASS", "minhchien2310");
        String url  = "jdbc:mysql://" + host + ":3306/" + db + "?useSSL=false&allowPublicKeyRetrieval=true";

        Class.forName("com.mysql.cj.jdbc.Driver");

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", exchange -> {
            StringBuilder json = new StringBuilder();
            json.append("{\"service\":\"Project 3 - Java 17 + MySQL\",\"data\":[");
            try (Connection conn = DriverManager.getConnection(url, user, pass);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, order_code, total_amount FROM orders")) {
                boolean first = true;
                while (rs.next()) {
                    if (!first) json.append(",");
                    first = false;
                    json.append(String.format(
                        "{\"id\":%d,\"order_code\":\"%s\",\"total_amount\":%.2f}",
                        rs.getInt("id"),
                        rs.getString("order_code"),
                        rs.getDouble("total_amount")
                    ));
                }
            } catch (Exception e) {
                json = new StringBuilder("{\"error\":\"" + e.getMessage().replace("\"", "'") + "\"}");
            }
            if (!json.toString().startsWith("{\"error\"")) {
                json.append("]}");
            }

            byte[] response = json.toString().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.start();
        System.out.println("Java 17 Microservice running on port 8080");
    }
}