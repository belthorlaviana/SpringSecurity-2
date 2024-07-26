package com.example.SpringSecurity.exceptions.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.SpringSecurity.exceptions.CustomerNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<String> handleCustomerNotFoundException(CustomerNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}


/*
Explicación del Proceso

    Llamada al Servicio: El controlador llama al servicio para obtener un usuario por su name.
    Excepción en el Servicio: Si el customer no es encontrado, el servicio lanza una CustomerNotFoundException.
    Intercepción de Excepción: Spring Boot intercepta la CustomerNotFoundException no manejada.
    Manejo Global de Excepción: Spring busca un método en el @ControllerAdvice con @ExceptionHandler(CustomerNotFoundException.class). Encuentra handleCustomerNotFoundException y lo invoca.
    Respuesta HTTP: handleCustomerNotFoundException crea y devuelve una respuesta HTTP 404 con el mensaje de error.

Ventajas de este Enfoque

    Simplicidad: Los controladores se mantienen limpios y centrados en la lógica de manejo de solicitudes y respuestas.
    Reusabilidad: La lógica de manejo de excepciones se define una vez y se reutiliza en toda la aplicación.
    Mantenibilidad: Facilita el mantenimiento y la actualización de la lógica de manejo de errores, ya que está centralizada.





*/