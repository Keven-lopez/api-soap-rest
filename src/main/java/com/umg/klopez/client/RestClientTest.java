package com.umg.klopez.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Cliente REST de prueba usando el HttpClient incluido desde Java 11.
 * Antes de correr esta clase, asegúrate de tener RestServer corriendo.
 */
public class RestClientTest {

    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8081/api/temperatura?celsius=25"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Código de estado HTTP: " + response.statusCode());
        System.out.println("Cuerpo de la respuesta (JSON): " + response.body());

        // Prueba adicional: caso de error (sin parámetro) para ver el código 400
        HttpRequest requestError = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8081/api/temperatura"))
                .GET()
                .build();

        HttpResponse<String> responseError = client.send(requestError, HttpResponse.BodyHandlers.ofString());
        System.out.println();
        System.out.println("Prueba sin parámetro 'celsius':");
        System.out.println("Código de estado HTTP: " + responseError.statusCode());
        System.out.println("Cuerpo de la respuesta (JSON): " + responseError.body());
    }
}
