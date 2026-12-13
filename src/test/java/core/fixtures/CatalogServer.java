package core.fixtures;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public final class CatalogServer implements AutoCloseable {
    private final HttpServer server;

    public CatalogServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/catalog", exchange ->
                send(exchange, "text/html", """
                        <!doctype html>
                        <html lang="en">
                        <head><meta charset="utf-8"><title>Book Catalog</title></head>
                        <body>
                          <h1>Book Catalog</h1>
                          <button type="button" data-testid="browse-books"
                                  onclick="document.getElementById('book-list').hidden = false">
                            Browse books
                          </button>
                          <ul id="book-list" data-testid="book-list" hidden>
                            <li>Moonlight Atlas</li>
                            <li>River of Paper</li>
                          </ul>
                        </body>
                        </html>
                        """));
        server.start();
    }

    public String baseUrl() {
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    private static void send(HttpExchange exchange, String type, String content) throws IOException {
        try (exchange) {
            if (!exchange.getRequestURI().getPath().equals(exchange.getHttpContext().getPath())) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }
            if (!exchange.getRequestMethod().equals("GET")) {
                exchange.getResponseHeaders().set("Allow", "GET");
                exchange.sendResponseHeaders(405, -1);
                return;
            }
            byte[] body = content.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
        }
    }

    @Override
    public void close() {
        server.stop(0);
    }
}
