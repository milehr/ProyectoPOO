/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.hospipoo.view;

import com.mycompany.hospipoo.controller.HistoriaController;
import com.mycompany.hospipoo.controller.OrdenController;
import com.mycompany.hospipoo.controller.PacienteController;
import com.mycompany.hospipoo.model.Usuario;
import com.mycompany.hospipoo.repository.DataLoader;
import com.mycompany.hospipoo.repository.RepositorioHistorias;
import com.mycompany.hospipoo.repository.RepositorioOrdenes;
import com.mycompany.hospipoo.repository.RepositorioPacientes;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 *
 * @author miler
 */
public class MainFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    
        RepositorioPacientes repoPacientes = new RepositorioPacientes();
        RepositorioOrdenes repoOrdenes = new RepositorioOrdenes();
        RepositorioHistorias repoHistorias = new RepositorioHistorias();


        
    private PacienteController pacienteController = new PacienteController(repoPacientes);
    private Usuario usuarioActual;
    private Usuario usuarioAutenticado;
    private PanelPaciente panelPaciente;
    private PanelOrden panelOrden;
    private PanelHistoria panelHistoria;
    private PanelReportes panelReportes;
    /**
     * Creates new form MainFrame
     */
    
  
    public MainFrame() {
        initComponents();
        
        this.setLayout(new BorderLayout());

        this.add(panelMenuContainer, BorderLayout.WEST);
        this.add(panelContenido, BorderLayout.CENTER);

        this.setSize(900, 600);
        this.setLocationRelativeTo(null);

        //crear un unico controlador
        OrdenController ordenController = new OrdenController(repoOrdenes, repoPacientes);
        HistoriaController historiaController = new HistoriaController(repoHistorias, repoOrdenes);


        // cargar datos antes que los paneles
        DataLoader.cargarDatos(repoPacientes, repoOrdenes, repoHistorias, ordenController, historiaController);

        configurarPaneles();

        
        panelOrden.setOrdenController(ordenController);
   
        panelHistoria.setHistoriaController(historiaController);
        panelHistoria.setUsuarioActual(usuarioActual);
        panelHistoria.setOrdenController(ordenController);

    }
    
    public Usuario getUsuarioAutenticado() {
        return usuarioAutenticado;
    }

    public void setUsuarioAutenticado(Usuario usuario) {
        this.usuarioAutenticado = usuario;
    }

    public void setUsuarioActual(Usuario u) {
        this.usuarioActual = u;
    }
    
    
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
    private void configurarPaneles() {
        panelContenido.setLayout(new CardLayout());

        panelPaciente = new PanelPaciente();
        panelPaciente.setPacienteController(pacienteController);  

        panelOrden = new PanelOrden();
        panelHistoria = new PanelHistoria();
        panelReportes = new PanelReportes(repoPacientes, repoOrdenes, repoHistorias);
        
        panelOrden.setMainFrame(this); 

        panelContenido.add(new JPanel(), "vacio");
        panelContenido.add(panelPaciente, "panelPaciente");
        panelContenido.add(panelOrden, "panelOrden");
        panelContenido.add(panelHistoria, "panelHistoria");
        panelContenido.add(panelReportes, "panelReportes");
    }

    public void cargarMenu(Usuario u) {
        this.usuarioActual = u; 
        PanelMenu menu = new PanelMenu();
        menu.setMainFrame(this);
        menu.setUsuarioActual(u);
        
        panelOrden.setUsuarioActual(u);

        panelMenuContainer.removeAll();
        panelMenuContainer.add(menu);
        panelMenuContainer.revalidate();
        panelMenuContainer.repaint();
    }

    public void mostrarPanel(String nombrePanel) {
        if (nombrePanel.equals("panelOrden")) {
            panelOrden.setUsuarioActual(usuarioActual);  // 🔥
        }
        if (nombrePanel.equals("panelHistoria")) {
            panelHistoria.setUsuarioActual(usuarioActual);
        }

        CardLayout cl = (CardLayout) panelContenido.getLayout();
        cl.show(panelContenido, nombrePanel);
    }

    public void mostrarPanelVacio() {
        mostrarPanel("vacio");
    }
    
    private void initComponents() {//GEN-BEGIN:initComponents

        panelContenido = new javax.swing.JPanel();
        panelMenuContainer = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelContenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(panelContenido, java.awt.BorderLayout.CENTER);

        panelMenuContainer.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelMenuContainer, java.awt.BorderLayout.CENTER);

        pack();
    }//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelMenuContainer;
    // End of variables declaration//GEN-END:variables
}
