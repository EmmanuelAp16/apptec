package com.app.spring.app1.apptec.controllers;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.app.spring.app1.apptec.models.Alumno;



@RestController
@RequestMapping("/api")

public class DetallesInfoRestController {
    
    @GetMapping("/detalles_info")
    

    public Map<String, Object> info(){
          Alumno alumno1 = new Alumno("Emmanuel Vazquez Apolinar", "23281358", 5, "Ingeniería en Sistemas Computacionales", 9.5);


        Map<String, Object> modelo = new HashMap<>();
        modelo.put("Alumno", alumno1);
        return modelo;
    }

}
