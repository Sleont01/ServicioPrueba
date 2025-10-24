/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.RolJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.DAO.UsuarioJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Colonia;
import com.digis01.SLeonProgramacionNCapas.JPA.Direccion;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import com.digis01.SLeonProgramacionNCapas.JPA.Rol;
import com.digis01.SLeonProgramacionNCapas.JPA.Usuario;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestUnit {
    
    @Autowired
    public UsuarioJPADAOImplementation usuarioJPADAOImplementation;
        
        
    @Test
    public void add() {

        Usuario usuario = new Usuario();

        usuario.setNombre("Valeria");
        usuario.setApellidoPaterno("Leon");
        usuario.setFechaNacimiento(new java.sql.Date(2004, 8, 4));
        usuario.setApellidoMaterno("Trejo");
        usuario.setUsername("ValeriaRuge3227");
        usuario.setEmail("ValeL004@hotmail.com");
        usuario.setPassword("Password1*");
        usuario.setSexo("F");
        usuario.setTelefono("5567890123");
        usuario.setCelular("5567890123");
        usuario.setCURP("MNUEBEU7235488FEN");
        usuario.setImagen(null);
        usuario.Rol = new Rol();
        usuario.Rol.setIdRol(1);
        usuario.Direcciones = new ArrayList<>();
        Direccion direccion = new Direccion();
        direccion.setCalle("Paloma Negra");
        direccion.setNumeroExterior("110");
        direccion.setNumeroInterior("2A");
        direccion.Colonia = new Colonia();
        direccion.Colonia.setIdColonia(1);
        usuario.Direcciones.add(direccion);

        Result result = usuarioJPADAOImplementation.ADD(usuario);

        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);
        Assertions.assertFalse(usuario.getUsername().isEmpty(), "El username no debe estar vacío");
    }

    @Test
    public void getAll() {
        Result result = usuarioJPADAOImplementation.GetAll();

        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);

       
    }

//    @Test
//    public void Update(){
//        
//        Usuario usuario = new Usuario();
//        usuario.setIdUsuario(392);
//        usuario.setNombre("Lionel");
//        usuario.setApellidoPaterno("Leon");
//        usuario.setFechaNacimiento(new java.sql.Date(2004, 8, 4));
//        usuario.setApellidoMaterno("Alvares");
//        usuario.setUsername("AgustiL3227");
//        usuario.setEmail("Augus23092@hotmail.com");
//        usuario.setPassword("Password1*");
//        usuario.setSexo("M");
//        usuario.setTelefono("5567890123");
//        usuario.setCelular("5567890123");
//        usuario.setCURP("MNUEBEU7235488FEN");
//        usuario.setImagen(null);
//        usuario.Rol = new Rol();
//        usuario.Rol.setIdRol(1);
//        
//        Result result = usuarioJPADAOImplementation.Update(usuario);
//        
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNull(result.errorMessage);
//        Assertions.assertNotNull(result.object);
//    }
//    
//    @Test
//    public void Delete(){
//        
//        int idUsuario = 392;
//
//        
//        Result result = usuarioJPADAOImplementation.Delete(idUsuario);
//        
//        Assertions.assertTrue(result.correct);
//        Assertions.assertNull(result.errorMessage);
//        Assertions.assertNotNull(result.object);
//        
//        
//    }
    
    @Test
    public void GetById() {
        int idUsuario = 390;

        Result result = usuarioJPADAOImplementation.GetById(idUsuario);
        
        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);
    }
    


    
    }
