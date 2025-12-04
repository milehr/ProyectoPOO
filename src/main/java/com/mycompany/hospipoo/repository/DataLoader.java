/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospipoo.repository;

import com.mycompany.hospipoo.controller.HistoriaController;
import com.mycompany.hospipoo.controller.OrdenController;
import com.mycompany.hospipoo.model.HistoriaClinica;
import com.mycompany.hospipoo.model.Paciente;
import com.mycompany.hospipoo.model.Usuario;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;


/**
 *
 * @author miler
 */
public class DataLoader {

    public static void cargarDatos(
        RepositorioPacientes repoPacientes,
        RepositorioOrdenes repoOrdenes,
        RepositorioHistorias repoHistorias,
        OrdenController ordenController,
        HistoriaController historiaController
) {
    InputStream is = DataLoader.class.getResourceAsStream("/datos.txt");

    if (is == null) {
        System.out.println("❌ ERROR: No se encontró datos.txt dentro de resources.");
        return;
    }

    try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {

        String linea;
        while ((linea = br.readLine()) != null) {

            if (linea.startsWith("#") || linea.isBlank()) continue;

            String[] parts = linea.split(";");

            switch (parts[0]) {
                case "PACIENTE" -> {
                    String nombre = parts[1];
                    String documento = parts[2];
                    int edad = Integer.parseInt(parts[3]);
                    String direccion = parts[4];

                    repoPacientes.agregar(new Paciente(nombre, documento, edad, direccion));
                }

                case "ORDEN" -> {
                    String doc = parts[1];
                    String servicio = parts[2];
                    String rolCreador = parts[3];

                    Usuario creador = new Usuario(
                            rolCreador,  // cargo
                            "system",    // usuario
                            "system",    // contraseña
                            rolCreador   // rol
                    );

                    ordenController.crearOrden(doc, servicio, creador);
                }

                case "HISTORIA" -> {
                    String documento = parts[1];    // Documento del paciente
                    int idOrden = Integer.parseInt(parts[2]);   // ID de la orden asociada
                    String nota = parts[3];         // Nota clínica
                    String rolCreador = parts[4];   // Debe ser MEDICO

                    // Crear al usuario médico que generó la historia
                    Usuario medico = new Usuario(
                            "medico_" + documento,
                            "system",
                            "system",
                            rolCreador // Debe ser MEDICO
                    );

                    try {
                        // HistoriaController valida que exista la orden y que el usuario sea médico
                        historiaController.crearHistoria(idOrden, nota, medico);

                        System.out.println("✔ Historia cargada para paciente " + documento);

                    } catch (Exception e) {
                        System.out.println("❌ Error creando historia para paciente " + documento + ": " + e.getMessage());
                    }
                }
            }
        }

        System.out.println("✔ Datos cargados exitosamente desde datos.txt");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

