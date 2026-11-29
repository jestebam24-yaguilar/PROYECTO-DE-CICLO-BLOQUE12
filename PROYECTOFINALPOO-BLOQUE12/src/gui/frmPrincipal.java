/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import utilitario.EscritorioPersonalizado;
import utilitario.Sistema;

/**
 *
 * @author Lee
 */
public class frmPrincipal extends javax.swing.JFrame {
    private EscritorioPersonalizado escritorio;

    public frmPrincipal() {
        initComponents();
        escritorio = new EscritorioPersonalizado();
        this.setContentPane(escritorio);
        aplicarPermisos();
    }
    
    //Si falta el icono no se cae el sistema
    private ImageIcon icono(String nombre){
        java.net.URL ruta = getClass().getResource("/imagenes/" + nombre);
        if(ruta == null){
            return null;
        }
        return new ImageIcon(ruta);
    }
    
    private JMenuItem crearItem(String texto, String imagen, JMenu menu){
        JMenuItem item = new JMenuItem(texto);
        item.setIcon(icono(imagen));
        menu.add(item);
        return item;
    }

    private void initComponents() {
        menuBar = new JMenuBar();
        mnMantenimiento = new JMenu("Mantenimiento");
        mnVentas = new JMenu("Ventas");
        mnObra = new JMenu("Obra");
        mnReportes = new JMenu("Reportes");
        mnSalir = new JMenu("Salir");
        
        mnMantenimiento.setIcon(icono("mantenimiento.png"));
        mnVentas.setIcon(icono("book.png"));
        mnObra.setIcon(icono("edit.png"));
        mnReportes.setIcon(icono("reporte.png"));
        mnSalir.setIcon(icono("cerrar.png"));
        
        mnitmEmpleados = crearItem("Empleados", "edit.png", mnMantenimiento);
        
        mnitmCerrarSesion = crearItem("Cerrar sesion", "cerrar.png", mnSalir);
        mnitmSalir = crearItem("Salir del sistema", "cerrar.png", mnSalir);
        
        menuBar.add(mnMantenimiento);
        menuBar.add(mnVentas);
        menuBar.add(mnObra);
        menuBar.add(mnReportes);
        menuBar.add(mnSalir);
        setJMenuBar(menuBar);

        mnitmEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmMantenimientoEmpleados frm = new frmMantenimientoEmpleados();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnitmCerrarSesionActionPerformed(evt);
            }
        });
        mnitmSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                System.exit(0);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: SISTEMA CONSTRUCTORA E INMOBILIARIA :.");
        setSize(900, 600);
    }
    
    //Cada rol solo ve las opciones que le corresponden (polimorfismo con puedeAcceder)
    private void aplicarPermisos(){
        if(Sistema.empleadoActual == null){
            return;
        }
        setTitle(".: SISTEMA CONSTRUCTORA E INMOBILIARIA :. - " + Sistema.empleadoActual.getNombreCompleto()
                + " (" + Sistema.empleadoActual.getRol() + ")");
        mnitmEmpleados.setVisible(Sistema.empleadoActual.puedeAcceder("Personal"));
    }
    
    private void mnitmCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
        int respuesta = JOptionPane.showConfirmDialog(this, "Desea cerrar sesion?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if(respuesta == JOptionPane.YES_OPTION){
            Sistema.empleadoActual = null;
            frmLogin frm = new frmLogin();
            frm.setLocationRelativeTo(null);
            frm.setVisible(true);
            this.dispose();
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }catch(Exception e){
            e.printStackTrace();
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                frmPrincipal frm = new frmPrincipal();
                frm.setExtendedState(MAXIMIZED_BOTH);
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
    }

    // Variables declaration
    private JMenuBar menuBar;
    private JMenu mnMantenimiento;
    private JMenu mnVentas;
    private JMenu mnObra;
    private JMenu mnReportes;
    private JMenu mnSalir;
    private JMenuItem mnitmEmpleados;
    private JMenuItem mnitmCerrarSesion;
    private JMenuItem mnitmSalir;
    // End of variables declaration
}
