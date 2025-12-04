/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospipoo;

import com.mycompany.hospipoo.controller.OrdenController;
import com.mycompany.hospipoo.repository.DataLoader;
import com.mycompany.hospipoo.repository.RepositorioOrdenes;
import com.mycompany.hospipoo.repository.RepositorioPacientes;
import com.mycompany.hospipoo.view.LoginFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author miler
 */
public class HospiPOO {

    public static void main(String[] args) {
           // Asegura que la GUI se ejecute en el hilo de eventos de Swing
          
        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}
