package com.umg.klopez.client;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;
import java.io.IOException;

/**
 * Cliente SOAP de prueba. Arma manualmente un mensaje SOAP (usando SAAJ)
 * y lo envía al endpoint publicado por SoapServer.
 *
 * IMPORTANTE: el namespace por defecto que genera JAX-WS es la inversión
 * del nombre del paquete de la interfaz de servicio. Como la interfaz
 * está en el paquete "com.uamg.temperatura.soap", el namespace por
 * defecto es "http://soap.temperatura.uamg.com/".
 *
 * Si quieres confirmarlo tú mismo, con el SoapServer corriendo, abre en
 * el navegador: http://localhost:8080/ws/temperatura?wsdl
 * y revisa el atributo targetNamespace.
 *
 * Antes de correr esta clase, asegúrate de tener SoapServer corriendo.
 */
public class SoapClientTest {

    private static final String NAMESPACE = "http://soap.temperatura.uamg.com/";
    private static final String ENDPOINT_URL = "http://localhost:8080/ws/temperatura";

    public static void main(String[] args) {
        try {
            SOAPConnectionFactory connectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection connection = connectionFactory.createConnection();

            SOAPMessage request = crearMensajeSolicitud(25.0);

            System.out.println("----- Solicitud SOAP enviada -----");
            request.writeTo(System.out);
            System.out.println();

            SOAPMessage response = connection.call(request, ENDPOINT_URL);

            System.out.println("----- Respuesta SOAP recibida -----");
            response.writeTo(System.out);
            System.out.println();

            connection.close();
        } catch (Exception e) {
            System.err.println("Error al invocar el servicio SOAP. ¿Está corriendo SoapServer?");
            e.printStackTrace();
        }
    }

    private static SOAPMessage crearMensajeSolicitud(double celsius) throws Exception {
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage message = messageFactory.createMessage();

        SOAPPart soapPart = message.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("tem", NAMESPACE);

        SOAPBody body = envelope.getBody();
        SOAPElement operationElement = body.addChildElement("celsiusAFahrenheit", "tem");
        SOAPElement paramElement = operationElement.addChildElement("celsius");
        paramElement.addTextNode(String.valueOf(celsius));

        message.saveChanges();
        return message;
    }
}
