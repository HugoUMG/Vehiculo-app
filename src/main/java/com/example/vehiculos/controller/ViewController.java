package com.example.vehiculos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
    @GetMapping("/vehiculo_form.html")
    public String mostrarFormulario() {
        return "vehiculo_form"; // sin .html, Spring busca en templates/
    }
}
