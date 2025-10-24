/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas;

import com.digis01.SLeonProgramacionNCapas.DAO.ColoniaJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.DAO.DireccionJPADAOImplementation;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 *
 * @author digis
 */
@SpringBootTest
public class TestUnitColonia {
    
     @Autowired
    public ColoniaJPADAOImplementation coloniaJPADAOImplementation;
    
    @Test
    public void GetbyId() {
        
         Result result = coloniaJPADAOImplementation.ColoniaByMunicipio(1);

        assertTrue(result.correct);
        assertNotNull(result.objects);
        assertFalse(result.objects.isEmpty());
    }
}
