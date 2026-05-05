package com.app.spring.app1.apptec.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;



@Controller
public class AppController {
    
    @GetMapping("/detalles_info")
    

    public String info (Model model){
        model.addAttribute("Titulo", "Detalles de la información");
        model.addAttribute("Servidor", "Bienvido a la app del tecnm" );
  
    
    
       
    
        return "detalles_info";
    }

}
