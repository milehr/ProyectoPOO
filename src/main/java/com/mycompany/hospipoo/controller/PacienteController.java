/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.controller;

/**
 *
 * @author miler
 */
import com.mycompany.hospipoo.exceptions.CampoVacioException;
import com.mycompany.hospipoo.exceptions.NombreInvalidoException;
import com.mycompany.hospipoo.exceptions.NumeroInvalidoException;
import com.mycompany.hospipoo.exceptions.PacienteDuplicadoException;
import com.mycompany.hospipoo.exceptions.PacienteNoEncontradoException;
import com.mycompany.hospipoo.model.Paciente;
import com.mycompany.hospipoo.repository.RepositorioPacientes;
import java.util.List;
import java.util.Optional;

public class PacienteController {
    private RepositorioPacientes repo;

    public PacienteController(RepositorioPacientes repo) {
        this.repo = repo;
    }

    public void crearPaciente(String nombre, String documento, String edadS , String direccion) throws PacienteDuplicadoException ,NombreInvalidoException, CampoVacioException, NumeroInvalidoException{
        // Validación del nombre
        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            throw new NombreInvalidoException("El nombre no puede contener números ni símbolos.");
        }
      
        int edad;
        try {
            edad = Integer.parseInt(edadS);
        } catch (NumberFormatException ex) {
            throw new NumeroInvalidoException("La edad debe ser un número válido.");
        }
        if (edad <= 0) {
            throw new NumeroInvalidoException("La edad debe ser un número mayor que cero.");
        }


        Optional<Paciente> existe = repo.buscarPorDocumento(documento);
        if (existe.isPresent()) throw new PacienteDuplicadoException("Paciente con documento " + documento + " ya existe.");
        Paciente p = new Paciente(nombre, documento, edad, direccion);
        repo.agregar(p);
    }
    
    
    
    private boolean isNullOrBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public Paciente buscarPorDocumento(String documento) throws PacienteNoEncontradoException {
        return repo.buscarPorDocumento(documento).orElseThrow(() ->
                new PacienteNoEncontradoException("Paciente con documento " + documento + " no encontrado."));
    }

    public List<Paciente> listar() {
        return repo.listar();
    }
}