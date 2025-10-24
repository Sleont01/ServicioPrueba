/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.digis01.SLeonProgramacionNCapas.Service;

import com.digis01.SLeonProgramacionNCapas.DAO.IRepositoryUsuario;
import com.digis01.SLeonProgramacionNCapas.JPA.Result;
import com.digis01.SLeonProgramacionNCapas.JPA.Rol;
import com.digis01.SLeonProgramacionNCapas.JPA.Usuario;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author digis
 */
@Service
public class ServiceUsuario {
    
    @Autowired
    private IRepositoryUsuario iRepositoryUsuario;
    
    public Result BajaLogica(int idUsuario) {
        Result result = new Result();
        try {
            Optional<Usuario> usuarioOpt = iRepositoryUsuario.findById(idUsuario);

            if (usuarioOpt.isPresent()) {
                Usuario usuario = usuarioOpt.get();
                
                // Cambiar el estado: si estaba activo (1) se vuelve inactivo (0), y viceversa
                usuario.setStatus(usuario.getStatus() == 1 ? 0 : 1);
                
                // Guardar los cambios en la base de datos
                iRepositoryUsuario.save(usuario);

                result.correct = true;
                result.object = usuario;
               
            } else {
                result.correct = false;
            }
        } catch (Exception ex) {
            result.correct = false;
            result.ex = ex;
            result.errorMessage = ex.getLocalizedMessage();
        }

        return result;
    }
    
       public Result GetById(int IdUsuario) {

        Result result = new Result();

        try {

            Optional<Usuario> usuario = iRepositoryUsuario.findById(IdUsuario);

            if (usuario.isPresent()) {
                result.object = usuario;
                result.correct = true;
            }

            //result.object = iRepositoryUsuario.findById(IdUsuario);
            //result.correct = true;
            //return ResponseEntity.status(result.status).body(result);
            //return ResponseEntity.status(200).body(result);
        } catch (Exception ex) {
            result = new Result();
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;
            //return ResponseEntity.status(500).body(result);
        }

        return result;
    }

    //Obtener a un usuario (y sus direcciones)
    public Result GetDetail(int IdUsuario) {

        Result result = new Result();

        try {

            Optional<Usuario> usuario = iRepositoryUsuario.findById(IdUsuario);

            if (usuario.isPresent()) {
                result.object = usuario;
                result.correct = true;
            }

        } catch (Exception ex) {
            result = new Result();
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }

        return result;

    }

    //Agregar a un usuario
    public Result Add(@RequestBody Usuario usuario) {

        Result result = new Result();

        try {
            usuario.setStatus(1);
            usuario.Direcciones.get(0).Usuario = usuario;
            Usuario savedUser = iRepositoryUsuario.save(usuario);

            result.object = savedUser;
            result.correct = true;

        } catch (Exception ex) {
            result = new Result();
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }

        return result;
    }

    //Actualizar a un usuario
    public Result Update(@RequestBody Usuario usuario) {

        Result result = new Result();

        try {
            Optional<Usuario> usuarioFind = iRepositoryUsuario.findById(usuario.getIdUsuario());

            if (usuarioFind.isPresent()) {

                Usuario usuarioExistente = usuarioFind.get();

                usuarioExistente.setNombre(usuario.getNombre());
                usuarioExistente.setApellidoPaterno(usuario.getApellidoPaterno());
                usuarioExistente.setFechaNacimiento(usuario.getFechaNacimiento());
                usuarioExistente.setApellidoMaterno(usuario.getApellidoMaterno());
                usuarioExistente.setUsername(usuario.getUsername());
                usuarioExistente.setEmail(usuario.getEmail());
                usuarioExistente.setPassword(usuario.getPassword());
                usuarioExistente.setSexo(usuario.getSexo());
                usuarioExistente.setTelefono(usuario.getTelefono());
                usuarioExistente.setCelular(usuario.getCelular());
                usuarioExistente.setCURP(usuario.getCURP());
                usuarioExistente.Rol = new Rol();
                usuarioExistente.Rol.setIdRol(usuario.Rol.getIdRol());
                usuarioExistente.setImagen(usuario.getImagen());
                

                Usuario updatedUser = iRepositoryUsuario.save(usuarioExistente);
                result.object = updatedUser;
                result.correct = true;
            }

        } catch (Exception ex) {
            result = new Result();
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }

        return result;

    }

    //Eliminar a un usuario
    public Result Delete(int IdUsuario) {
        Result result = new Result();

        try {
            Optional<Usuario> usuarioFind = iRepositoryUsuario.findById(IdUsuario);

            if (usuarioFind.isPresent()) {
                iRepositoryUsuario.deleteById(IdUsuario);
                result.correct = true;
            }

            result.correct = true;

        } catch (Exception ex) {
            result = new Result();
            result.correct = false;
            result.errorMessage = ex.getLocalizedMessage();
            result.ex = ex;

        }

        return result;
    }
    
//    @Autowired
//private IRepositoryUsuario usuarioRepository;
//
//@Autowired
//private EmailService emailService;
//
//public boolean recuperarContrasena(String correo) {
//    // Buscar usuario por correo
//    Usuario usuario = usuarioRepository.findByEmail(correo);
//
//    // Validar si el usuario existe
//    if (usuario != null) {
//        String nuevaContrasena = generarNuevaContrasena();
//        usuario.setPassword(nuevaContrasena);
//        usuarioRepository.save(usuario);
//
//        String mensaje = "Hola " + usuario.getNombre() + 
//                         ", tu nueva contraseña es: " + nuevaContrasena;
//
////        emailService.enviarCorreo(usuario.getEmail(), 
////                                  "Recuperación de contraseña", 
////                                  mensaje);
//
//        return true;
//    } else {
//        return false;
//    }
//}
//
//
//    private String generarNuevaContrasena() {
//        int longitud = 8;
//        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
//        StringBuilder sb = new StringBuilder();
//
//        for (int i = 0; i < longitud; i++) {
//            int index = (int) (Math.random() * caracteres.length());
//            sb.append(caracteres.charAt(index));
//        }
//
//        return sb.toString();
//    }

    
}
