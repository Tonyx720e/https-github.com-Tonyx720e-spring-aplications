package com.informaticonfig.spring.app1.springboot_aplications.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/parametros")
public class RequestParamControllers {
    @GetMapping("/detalle")
    public ParametroDTO detalle(@RequestParam(required = false , defaultValue = "No porpocionastes ningun valor") String informacion) {
        ParametroDTO parametroDTO1 = new ParametroDTO();
        parametroDTO1.setInformacion(informacion);
        return parametroDTO1;
    }
    /*
     * Este controlador maneja las peticiones de tipo GET
     * y devuelve un objeto ParametroDTO con la informacion proporcionada.
     * Utiliza la anotacion @RequestParam para capturar los parametros de la peticion en la URL.
     * * La anotacion @RestController indica que este controlador es un controlador REST,
     * lo que significa que los metodos de este controlador devuelven datos en formato JSON
     * y no vistas HTML.
     */
    

}
