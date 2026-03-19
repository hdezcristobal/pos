package com.cristobalhernandez.pos.articulo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hdez.cristobal
 */
@RestController
public class HolaController {
    @GetMapping("/hola")
    public String saludar() {
        return "Hola Mundo";
    }
}
