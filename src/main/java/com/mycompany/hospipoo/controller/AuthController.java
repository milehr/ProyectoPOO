/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.controller;

import com.mycompany.hospipoo.model.Usuario;
import java.util.ArrayList;

/**
 *
 * @author miler
 */


public class AuthController {
   private ArrayList<Usuario> usuarios = new ArrayList<>();

    public AuthController() {
        // Usuarios quemados para pruebas
        usuarios.add(new Usuario("Laura Pérez", "123", "admin", "FACTURADOR"));
        usuarios.add(new Usuario("Dr. Juan Ruiz", "154", "medico1", "MEDICO"));
    }

    public Usuario autenticar(String user, String pass) {
        for (Usuario u : usuarios) {
            if (u.getDocumento().equals(user) && u.getContraseña().equals(pass)) {
                return u;
            }
        }
        return null;
    }
}
