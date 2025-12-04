/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.controller;

import com.mycompany.hospipoo.exceptions.PacienteNoEncontradoException;
import com.mycompany.hospipoo.exceptions.ServicioNoPermitidoException;
import com.mycompany.hospipoo.exceptions.UsuarioNoAutorizadoException;
import com.mycompany.hospipoo.model.Facturador;
import com.mycompany.hospipoo.model.OrdenServicio;
import com.mycompany.hospipoo.model.Paciente;
import com.mycompany.hospipoo.model.Usuario;
import com.mycompany.hospipoo.repository.RepositorioOrdenes;
import com.mycompany.hospipoo.repository.RepositorioPacientes;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OrdenController {

    private RepositorioOrdenes repoOrdenes;
    private RepositorioPacientes repoPacientes;

    // Servicios que el hospital ofrece como "especialidades" que REQUIEREN paso por MG
    private final List<String> serviciosEspecializados = Arrays.asList(
            "Dermatología", "Ortopedia", "Psicología", "Medicina Interna", "Consulta Externa"
    );

    // Servicios que NO requieren consulta previa de Medicina General (pero sí orden)
    private final List<String> serviciosSinConsulta = Arrays.asList(
            "Vacunación", "Fisioterapia"
    );

    public OrdenController(RepositorioOrdenes ro, RepositorioPacientes rp) {
        this.repoOrdenes = ro;
        this.repoPacientes = rp;
    }
    
    public OrdenServicio crearRemision(Paciente paciente, String servicioEspecialidad, Usuario medico) 
        throws ServicioNoPermitidoException, UsuarioNoAutorizadoException {

        if (medico == null) {
            throw new UsuarioNoAutorizadoException("Debe identificarse un médico para crear la remisión.");
        }

        // Solo médicos pueden crear remisiones
        if (!"MEDICO".equalsIgnoreCase(medico.getRol())) {
            throw new UsuarioNoAutorizadoException("Solo los médicos pueden crear remisiones.");
        }

        // Validar que la especialidad sea permitida
        boolean esEspecialidad = serviciosEspecializados.stream()
                .anyMatch(s -> s.equalsIgnoreCase(servicioEspecialidad));
        if (!esEspecialidad) {
            throw new ServicioNoPermitidoException(
                "No se puede remitir a " + servicioEspecialidad + ". Solo especialidades válidas.");
        }

        // Crear la orden de remisión con cargo “Remisión médica”
        OrdenServicio remision = new OrdenServicio(paciente, servicioEspecialidad, medico, "Remisión médica");
        repoOrdenes.guardar(remision);  // guardar en repositorio de órdenes
        return remision;
    }

    /**
     * Crea una orden para UN solo servicio (según JComboBox).
     * - Paciente debe existir.
     * - Servicio debe estar dentro de los permitidos.
     * - Si es una especialidad (en serviciosEspecializados) el paciente debe
     *   haber pasado por Medicina General (tener al menos una orden de Medicina General).
     * - Pueden crear la orden: Medico y Facturador (se valida con instanceof).
     *
     * @param documentoPaciente documento del paciente
     * @param servicio nombre del servicio seleccionado
     * @param creador  usuario que crea la orden (no puede ser null)
     * @return la OrdenServicio creada
     * @throws PacienteNoEncontradoException si el paciente no está registrado
     * @throws ServicioNoPermitidoException si el servicio no está permitido o falta MG
     * @throws UsuarioNoAutorizadoException si el creador no tiene permiso para crear órdenes
     */
    public OrdenServicio crearOrden(String documentoPaciente, String servicio, Usuario creador)
        throws PacienteNoEncontradoException, ServicioNoPermitidoException, UsuarioNoAutorizadoException {

    if (creador == null) {
        throw new UsuarioNoAutorizadoException("Debe identificarse un usuario para crear la orden.");
    }

    // Validación por rol
    String rol = creador.getRol();
    boolean esMedico = rol != null && rol.equalsIgnoreCase("MEDICO");
    boolean esFacturador = rol != null && rol.equalsIgnoreCase("FACTURADOR");

    if (!esMedico && !esFacturador) {
        throw new UsuarioNoAutorizadoException("Usuario con rol '" + rol + "' no está autorizado para crear órdenes.");
    }
    
    // ¿El paciente existe?
    Paciente p = repoPacientes.buscarPorDocumento(documentoPaciente)
            .orElseThrow(() ->
                    new PacienteNoEncontradoException("Paciente con documento " + documentoPaciente + " no encontrado.")
            );

    // Identificación del tipo de servicio
    boolean esEspecialidad = serviciosEspecializados.stream().anyMatch(s -> s.equalsIgnoreCase(servicio));
    boolean esSinConsulta = serviciosSinConsulta.stream().anyMatch(s -> s.equalsIgnoreCase(servicio));
    boolean esMG = servicio.equalsIgnoreCase("Medicina General");
     
    // Validar si es un servicio permitido
    if (!esMG && !esEspecialidad && !esSinConsulta) {
        throw new ServicioNoPermitidoException(
                "Servicio '" + servicio + "' no corresponde a los servicios del hospital."
        );
    }


    // REGLA 2: Especialidades → requieren MG previa (si no es remisión del médico)
    if (esEspecialidad) {
        boolean tieneMG = repoOrdenes.tieneConsultaMedicinaGeneral(p.getDocumento());

        // El MÉDICO sí puede crear remisión sin MG previa
        if (!tieneMG && !esMedico) {
            throw new ServicioNoPermitidoException(
                    "Para acceder a " + servicio + " el paciente debe haber pasado previamente por Medicina General."
            );
        }
    }

    // REGLA 3: Vacunación y Fisioterapia → no requieren MG
    // (NO necesitan validación extra)

    // Crear la orden con cargo
    String cargo = esMedico ? "Médico" : "Facturador administrativo";

    OrdenServicio orden = new OrdenServicio(p, servicio, creador, cargo);
    repoOrdenes.guardar(orden);

    return orden;
}


    // Métodos auxiliares para reportes
    public int totalOrdenes() {
        return repoOrdenes.totalOrdenes();
    }
    
    public Optional<OrdenServicio> buscarPorId(int idOrden) {
        return repoOrdenes.buscarPorId(idOrden);
    }


    public long contarRemisiones() {
        return repoOrdenes.contarRemisiones();
    }

    public List<OrdenServicio> listarOrdenes() {
        return repoOrdenes.listar();
    }
}