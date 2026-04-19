package org.iesbelen.jwt.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    @GetMapping("/saludo")
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("¡Hola! Has accedido con un Token JWT válido.");
    }
}
