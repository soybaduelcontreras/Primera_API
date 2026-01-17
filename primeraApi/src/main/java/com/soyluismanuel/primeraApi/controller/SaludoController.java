package com.soyluismanuel.primeraApi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apisaludos")
public class SaludoController {

    @GetMapping("/hola")
    public String holaLuis () {
        return "Hola Luis";
    }

    @GetMapping("/holanombre/{nombre}/{dia}")
    public String holaLuis2 (@PathVariable String nombre, @PathVariable int dia){
        return "Hola Luis!" + nombre +"Tu Dia es." + dia;
    }
}
