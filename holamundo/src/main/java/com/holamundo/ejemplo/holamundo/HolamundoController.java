package com.holamundo.ejemplo.holamundo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
    public class HolamundoController {
    @GetMapping("/")
    public String index (){
        return"hola mi gente";
    }
    
}
