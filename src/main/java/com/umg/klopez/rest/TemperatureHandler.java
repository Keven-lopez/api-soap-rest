package com.umg.klopez.rest;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Maneja las peticiones REST del recurso /api/temperatura.
 * Responde siempre en formato JSON y utiliza códigos HTTP apropiados:
 *   200 OK                  -> conversión exitosa
 *   400 Bad Request         -> falta el parámetro o no es numérico
 *   405 Method Not Allowed  -> método distinto de GET
 *
 * Ejemplo de uso:
 *   GET http://localhost:8081/api/temperatura?celsius=25
 */
public class TemperatureHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        if (!"GET".equalsIgnoreCase(method)) {
            sendJson(exchange, 405, "{\"error\":\"Metodo no permitido. Use GET.\"}");
            return;
        }

        Map<String, String> params = parseQuery(exchange.getRequestURI());
        String celsiusParam = params.get("celsius");

        if (celsiusParam == null || celsiusParam.isBlank()) {
            sendJson(exchange, 400, "{\"error\":\"Falta el parametro 'celsius'. Ejemplo: /api/temperatura?celsius=25\"}");
            return;
        }

        double celsius;
        try {
            celsius = Double.parseDouble(celsiusParam);
        } catch (NumberFormatException e) {
            sendJson(exchange, 400, "{\"error\":\"El parametro 'celsius' debe ser un valor numerico.\"}");
            return;
        }

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        String json = String.format(
                java.util.Locale.US,
                "{\"celsius\":%.2f,\"fahrenheit\":%.2f}",
                celsius, fahrenheit
        );

        sendJson(exchange, 200, json);
    }

    private Map<String, String> parseQuery(URI uri) {
        Map<String, String> result = new HashMap<>();
        String query = uri.getQuery();
        if (query == null || query.isBlank()) {
            return result;
        }
        for (String pair : query.split("&")) {
            String[] kv = pair.split("=", 2);
            if (kv.length == 2) {
                result.put(kv[0], kv[1]);
            }
        }
        return result;
    }

    private void sendJson(HttpExchange exchange, int statusCode, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
