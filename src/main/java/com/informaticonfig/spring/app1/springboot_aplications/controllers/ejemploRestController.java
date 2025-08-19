package com.informaticonfig.spring.app1.springboot_aplications.controllers;



import java.util.HashMap;

import java.util.Map;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.informaticonfig.spring.app1.models.Empleados;
import com.informaticonfig.spring.app1.models.dto.ClaseDTO;

@RestController
@RequestMapping("/api")
public class ejemploRestController {

    /*public static List<Empleados> empleados = new ArrayList<>();
    static{
        empleados.add(new Empleados("Tony", "Medina", "tony@gmail.com", "Calle Falsa 123", 1, 30 ));

    }*/   
     @GetMapping(path = "/detalles_info2")
    // Este metodo se encarga de mostrar la informacion del servidor
    // y de la aplicacion, como el titulo, nombre del servidor e ip.

    
    public Map<String, Object> detalles_info2() {

        Empleados empleado1 = new Empleados("Tony", "Medina", "tony@gmail.com", "Calle Falsa 123", 1, 30);
        Empleados empleado2 = new Empleados("Dylan", "Medina", "disak@gmail.com", "Bamú nro 6", 1, 8);
        
        Map<String, Object> respuesta = new HashMap<>();

        respuesta.put("Empleado", "Datos del Empleado");
        respuesta.put("Informacion", empleado1);

        respuesta.put("Empleado", "Datos hijo Empleado");
        respuesta.put("Informacion hijo", empleado2);
        
        return respuesta; 
        
        }
    
        @GetMapping("/detalles_DTO")
        public ClaseDTO detallesDTO(){
            ClaseDTO detallesDTO = new ClaseDTO();
            detallesDTO.setTitulo("Administrador");
            detallesDTO.setUsuario("tonymedina.dev");
            return detallesDTO;
        }
     }
    
                                                          

