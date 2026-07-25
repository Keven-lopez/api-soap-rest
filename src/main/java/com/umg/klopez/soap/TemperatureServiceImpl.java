package com.umg.klopez.soap;

import javax.jws.WebService;

/**
 * Implementación del servicio SOAP.
 * La operación funcional convierte una temperatura de Celsius a Fahrenheit.
 */
@WebService(
        endpointInterface = "com.uamg.temperatura.soap.TemperatureService",
        serviceName = "TemperatureService",
        portName = "TemperatureServicePort"
)
public class TemperatureServiceImpl implements TemperatureService {

    @Override
    public double celsiusAFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
