package com.evaluacion.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.evaluacion.app.model.producto;

@Controller
public class productoController {

    @GetMapping(path="/ver-producto")
    public String gestionProductos(Model model) {
        
        producto producto = new producto(1,"Coca Cola", "Energizantes", 10, 2.50);

        model.addAttribute("item", producto);
        
        return "detalleProducto";
    }
}