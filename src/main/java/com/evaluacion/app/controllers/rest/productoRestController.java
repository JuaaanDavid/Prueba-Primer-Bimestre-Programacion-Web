package com.evaluacion.app.controllers.rest;

import java.util.HashMap;

import java.util.Map;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.evaluacion.app.model.producto;

@RestController
@RequestMapping("/api/v1")
public class productoRestController {

    @RequestMapping(path="/productos", method=RequestMethod.GET)
    public Map<String, Object> getproductos() {
        
        producto productos = new producto(1,"Coca Cola", "Energizantes", 10, 2.50);
        Map<String, Object> respuesta = new HashMap<>();
        
        respuesta.put("Item", productos);
        
        return respuesta;
    }
}