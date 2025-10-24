/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.PaisJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * @author digis
 */
@SpringBootTest
public class TestUnitPais {
    
    @Autowired
    public PaisJPADAOImplementation paisJPADAOImplementation;
    
     @Test
    public void GetallPais(){
        
        Result result = paisJPADAOImplementation.GetAll();
        
        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);
        
    }
    
}
