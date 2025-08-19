package com.informaticonfig.spring.app1.springboot_aplications.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.informaticonfig.spring.app1.models.Empleados;
import com.informaticonfig.spring.app1.models.Familia;

@Controller
public class ejemploControlador {

    /* Este controlador maneja las peticiones de tipo GET
     * y devuelve vistas HTML con la informacion de los empleados y sus familias.
     * Utiliza Thymeleaf como motor de plantillas para renderizar las vistas.
     * Modelo vista controlador (MVC) es un patron de diseño que separa la logica de negocio, la presentacion y el control de flujo de la aplicacion.
     */

    @GetMapping("/detalles_info")
    // Este metodo se encarga de mostrar la informacion del servidor
    // y de la aplicacion, como el titulo, nombre del servidor e ip.
    public String info(Model model) {
        Empleados empleado1 = new Empleados( "Tony", "Medina", "tony@gmail.com", null, 1, 30);
        model.addAttribute("empleado", empleado1);
        return "detalles_info";
        
        }
    @GetMapping("/detalles_familia")
    public String infoFamiliaEmpleados(Model model){
        Familia familiar = new Familia("Dylan", "Medina", "Hijo 2", 8);
        model.addAttribute("familiar", familiar);
        return "detalles_familia";     }

    @ModelAttribute("Empleado")
    public List<Empleados> empleados(){
        return Arrays.asList(new Empleados("Miguel", "de Cervantes", "invento@singapur.es", "Calle de la Imaginación 456", 2, 45),
                             new Empleados("Isabel", "Allende", "DBZ@japon.com", "Avenida de la Literatura 789", 3, 50),
                             new Empleados("Gabriel", "García Márquez", "dbs@vnzla.com", "Calle del Realismo Mágico 101", 4, 60),    
                             new Empleados("J.K.", "Rowling", "vit@vnzla.com.ve", "Calle de la Magia 202", 5, 55),
                             new Empleados ("George", "Orwell", "intel@hotmail.com", "Calle de la Distopía 303", 6, 65),
                             new Empleados("Jane", "Austen", "changomix@jacobo.com.net", "Calle de la Novela 404", 7, 70)
                             );
                             /* la anotacion @ModelAtribute
                              * permite que el metodo se ejecute antes de cada peticion
                              * y que el resultado se agregue al modelo.
                                * Esto es util para agregar datos comunes a todas las vistas que este controlador maneja.
                              */
    }

    }                                                       

