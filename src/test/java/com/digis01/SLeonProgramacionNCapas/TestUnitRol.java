/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.RolJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestUnitRol {
    
    @Autowired
    public RolJPADAOImplementation rolJPADAOImplementation;
    
     @Test
    public void GetallRol(){
        
        Result result = rolJPADAOImplementation.GetAll();
        
        Assertions.assertTrue(result.correct);
        Assertions.assertNull(result.errorMessage);
        Assertions.assertNotNull(result.object);
        
    }
    
    
}
