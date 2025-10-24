/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.Service;

import com.digis01.SLeonProgramacionNCapas.DAO.IRepositoryUsuario;
import com.digis01.SLeonProgramacionNCapas.JPA.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 *
 * @author digis
 */
@Service
public class CustomerDetailsService implements UserDetailsService{
    
     private final IRepositoryUsuario iUsuario;

    public CustomerDetailsService(IRepositoryUsuario iUsuario) {
        this.iUsuario = iUsuario;
    }
    
    @Override
    public UserDetails loadUserByUsername(String Username) throws UsernameNotFoundException {
         Usuario usuario = iUsuario.findByUserName(Username);
        
        return User.withUsername(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.Rol.getNombre())
                .accountLocked(!(usuario.getStatus() == 1))
                .disabled(!(usuario.getStatus() == 1))
                .build();
    }
    
}
