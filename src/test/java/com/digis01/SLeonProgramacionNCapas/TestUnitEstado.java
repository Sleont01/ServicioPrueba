/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.EstadoJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * @author digis
 */
@SpringBootTest
public class TestUnitEstado {
    
     @Autowired
    public EstadoJPADAOImplementation estadoJPADAOImplementation;
    
     @Test
    public void GetByIdPais(){
        
        int idPais = 6;  
        
        Result result = estadoJPADAOImplementation.EstadoByPais(idPais);
        
        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        assertNotNull(result.objects);
    
    }
    
}
