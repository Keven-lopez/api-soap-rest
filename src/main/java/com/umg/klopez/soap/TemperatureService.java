package com.umg.klopez.soap;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

/**
 * Interfaz del endpoint SOAP (SEI - Service Endpoint Interface).
 * Se usa el enfoque "Code First": se define la interfaz Java anotada
 * y JAX-WS genera automáticamente el contrato WSDL a partir de ella.
 */
@WebService
public interface TemperatureService {

    @WebMethod(operationName = "celsiusAFahrenheit")
    @WebResult(name = "fahrenheit")
    double celsiusAFahrenheit(@WebParam(name = "celsius") double celsius);
}
