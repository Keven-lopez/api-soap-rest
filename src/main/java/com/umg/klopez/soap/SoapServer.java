package com.umg.klopez.soap;

import javax.xml.ws.Endpoint;

/**
 * Publica el servicio SOAP en un puerto HTTP embebido (sin necesidad de
 * un servidor de aplicaciones externo). JAX-WS genera el WSDL de forma
 * automática y lo expone en la URL del servicio + "?wsdl".
 */
public class SoapServer {

    public static void main(String[] args) {
        String url = "http://localhost:8080/ws/temperatura";

        Endpoint.publish(url, new TemperatureServiceImpl());

        System.out.println("=================================================");
        System.out.println(" Servicio SOAP publicado correctamente");
        System.out.println(" Endpoint : " + url);
        System.out.println(" WSDL     : " + url + "?wsdl");
        System.out.println("=================================================");
        System.out.println("El servidor quedará corriendo. Presiona Ctrl+C para detenerlo.");
    }
}
