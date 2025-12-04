/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.repository;

/**
 *
 * @author miler
 */
import com.mycompany.hospipoo.model.Paciente;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioPacientes {
    private List<Paciente> pacientes = new ArrayList<>();

    public void agregar(Paciente p) { pacientes.add(p); }
    public List<Paciente> listar() { return pacientes; }
    

    public Optional<Paciente> buscarPorDocumento(String doc) {
        return pacientes.stream().filter(p -> p.getDocumento().equals(doc)).findFirst();
    }

    public Optional<Paciente> buscarPorId(int id) {
        return pacientes.stream().filter(p -> p.getId() == id).findFirst();
    }
    
    public int getTotalPacientes() {
        return pacientes.size();
    }
}