/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.RestController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author digis
 */
@RestController
@RequestMapping("api")
public class PrivateController {
    
    @GetMapping("publico")
    public String publicEndpoint(){
        return "perfil publico";
    }
    
    @GetMapping("private")
    public String privateEndpoint(){
        return "perfil privado";
    }
    
    @GetMapping("admin")
    public String adminEndpoint(){
        return "perfil admin";
    }

    
}
