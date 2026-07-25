package com.umg.klopez.rest;

import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;

/**
 * Levanta un servidor HTTP embebido (com.sun.net.httpserver, incluido en el JDK,
 * sin necesidad de dependencias adicionales como Spring o Jersey) que expone
 * la operación de conversión de Celsius a Fahrenheit como API REST.
 */
public class RestServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);
        server.createContext("/api/temperatura", new TemperatureHandler());
        server.setExecutor(null); // usa el executor por defecto

        server.start();

        System.out.println("=================================================");
        System.out.println(" Servicio REST corriendo correctamente");
        System.out.println(" Recurso  : http://localhost:8081/api/temperatura?celsius=25");
        System.out.println("=================================================");
        System.out.println("El servidor quedará corriendo. Presiona Ctrl+C para detenerlo.");
    }
}
