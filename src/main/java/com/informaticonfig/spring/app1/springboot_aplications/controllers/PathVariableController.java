package com.informaticonfig.spring.app1.springboot_aplications.controllers;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.models.Empleados;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController

@RequestMapping("/api/variable")

public class PathVariableController {

@Value("${config.codigo}")
private int codigo;
@Value("${config.usuario}")
private String usuario;
@Value("${config.mensaje}")
private String mensaje;
@Value("${config.valores}")
private String[] valores;




    @GetMapping("/pagina1/{mensaje}")
    public ParametroDTO pagina1(@PathVariable String mensaje) {

        ParametroDTO parametroDTO = new ParametroDTO();
        parametroDTO.setInformacion(mensaje);
        return parametroDTO;
        
        }

        @PostMapping("/solicitud")     
        public Empleados CrearEmpleado(@RequestBody Empleados empleado){
            return empleado;
        }

        @GetMapping("/valores")
        public  Map<String, Object> values(){

            Map<String, Object> json = new HashMap<>();
            json.put("Usuario", usuario);
            json.put("Codigo", codigo);
            json.put("Mensaje", mensaje);
            json.put("Valores", valores);;

            return json;

            // Este metodo devuelve un mapa con los valores de las propiedades
            // configuradas en el archivo application.properties.
            // Utiliza la anotacion @Value para inyectar los valores de las propiedades
            // en las variables correspondientes.
            // El mapa contiene las claves "Usuario", "Codigo", "Mensaje" y "Valores"
            // con sus respectivos valores.

        }
        

}
