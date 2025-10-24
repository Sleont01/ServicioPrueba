/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.DireccionJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Colonia;
import com.digis01.SLeonProgramacionNCapas.JPA.Direccion;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import com.digis01.SLeonProgramacionNCapas.JPA.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * @author digis
 */
@SpringBootTest
public class TestUnitDireccion {
    
    @Autowired
    public DireccionJPADAOImplementation direccionJPADAOImplementation;
    
//    @Test
//    public void add() {
//        Direccion direccion = new Direccion();
//        
//        direccion.setCalle("Paloma Negra");
//        direccion.setNumeroExterior("9");
//        direccion.setNumeroInterior("3A");
//        direccion.Colonia = new Colonia();
//        direccion.Colonia.setIdColonia(1);
//        direccion.Usuario = new Usuario();
//        direccion.Usuario.setIdUsuario(390);
//        
//        Usuario usuario = new Usuario();
//        
//        usuario.setIdUsuario(390);
//        
//        usuario.Direcciones.add(direccion);
//        Result result = direccionJPADAOImplementation.ADD(usuario);
//
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNull(result.errorMessage);
//        Assertions.assertNotNull(result.object);
//    }
    
     @Test
    public void GetById() {
         Result result = direccionJPADAOImplementation.GetById(61);
        
        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);
    }
    
    
//    @Test
//    public void update() {
//        Direccion direccion = new Direccion();
//        
//        direccion.setIdDireccion(313);
//        direccion.setCalle("Paloma");
//        direccion.setNumeroExterior("10");
//        direccion.setNumeroInterior("2A");
//        direccion.Colonia = new Colonia();
//        direccion.Colonia.setIdColonia(1);
//        direccion.Usuario = new Usuario();
//        direccion.Usuario.setIdUsuario(390);
//        
//        Usuario usuario = new Usuario();
//        
//        usuario.setIdUsuario(390);
//        
//        usuario.Direcciones.add(direccion);
//        Result result = direccionJPADAOImplementation.Update(usuario);
//
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNull(result.errorMessage);
//        Assertions.assertNotNull(result.object);
//           
//    }
//    
//    @Test
//    public void delete() {
//         int IdDireccion = 309;
//
//        
//        Result result = direccionJPADAOImplementation.Delete(IdDireccion);
//        
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNull(result.errorMessage);
//        Assertions.assertNotNull(result.object);
//        
//        
//    
//    }
//    
    
    
    
}
