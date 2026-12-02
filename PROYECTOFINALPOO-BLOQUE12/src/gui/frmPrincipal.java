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
        if(utilitario.Tema.icono("mantenimiento.png") != null){
            setIconImage(utilitario.Tema.icono("mantenimiento.png").getImage());}
        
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
        mnitmProyectos = crearItem("Proyectos", "edit.png", mnMantenimiento);
        mnitmUnidades = crearItem("Unidades inmobiliarias", "edit.png", mnMantenimiento);
        mnitmAdicionales = crearItem("Adicionales y paquetes", "edit.png", mnMantenimiento);
        mnitmClientes = crearItem("Clientes", "edit.png", mnMantenimiento);
        
        mnitmVentas = crearItem("Separacion y venta", "vcsnormal.png", mnVentas);
        mnitmPagos = crearItem("Pagos y comprobantes", "archivo.png", mnVentas);
        mnitmEstadoCuenta = crearItem("Estado de cuenta", "consultar.png", mnVentas);
        
        mnitmAvance = crearItem("Avance de obra", "update_rotation.png", mnObra);
        mnitmEntrega = crearItem("Entrega y postventa", "vcsnormal.png", mnObra);
        mnitmVistaTorre = crearItem("Vista por torre y piso", "consultar.png", mnObra);
        
        mnitmReportes = crearItem("Reportes gerenciales", "reporte.png", mnReportes);
        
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
        mnitmProyectos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmMantenimientoProyectos frm = new frmMantenimientoProyectos();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmUnidades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmMantenimientoUnidades frm = new frmMantenimientoUnidades();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmAdicionales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmAdicionales frm = new frmAdicionales();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmMantenimientoClientes frm = new frmMantenimientoClientes();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmVentas frm = new frmVentas();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmPagos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmPagos frm = new frmPagos();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmEstadoCuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmEstadoCuenta frm = new frmEstadoCuenta();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmAvance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmAvanceObra frm = new frmAvanceObra();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmEntrega.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmEntregaPostventa frm = new frmEntregaPostventa();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmVistaTorre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmVistaTorre frm = new frmVistaTorre();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
        mnitmReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                frmReportes frm = new frmReportes();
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
        mnitmProyectos.setVisible(Sistema.empleadoActual.puedeAcceder("Proyectos"));
        mnitmUnidades.setVisible(Sistema.empleadoActual.puedeAcceder("Proyectos"));
        mnitmAdicionales.setVisible(Sistema.empleadoActual.puedeAcceder("Adicionales"));
        mnitmClientes.setVisible(Sistema.empleadoActual.puedeAcceder("Clientes"));
        mnitmVentas.setVisible(Sistema.empleadoActual.puedeAcceder("Ventas"));
        mnitmPagos.setVisible(Sistema.empleadoActual.puedeAcceder("Pagos"));
        mnitmEstadoCuenta.setVisible(Sistema.empleadoActual.puedeAcceder("Pagos"));
        mnitmAvance.setVisible(Sistema.empleadoActual.puedeAcceder("Avance"));
        mnitmEntrega.setVisible(Sistema.empleadoActual.puedeAcceder("Entrega"));
        mnitmReportes.setVisible(Sistema.empleadoActual.puedeAcceder("Reportes"));
        //La vista por torre es de consulta: la ven todos los roles
        
        //Un menu sin opciones visibles tambien se oculta
        mnMantenimiento.setVisible(mnitmEmpleados.isVisible() || mnitmProyectos.isVisible()
                || mnitmAdicionales.isVisible() || mnitmClientes.isVisible());
        mnVentas.setVisible(mnitmVentas.isVisible() || mnitmPagos.isVisible());
        mnReportes.setVisible(mnitmReportes.isVisible());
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
    private JMenuItem mnitmProyectos;
    private JMenuItem mnitmUnidades;
    private JMenuItem mnitmAdicionales;
    private JMenuItem mnitmClientes;
    private JMenuItem mnitmVentas;
    private JMenuItem mnitmPagos;
    private JMenuItem mnitmEstadoCuenta;
    private JMenuItem mnitmAvance;
    private JMenuItem mnitmEntrega;
    private JMenuItem mnitmVistaTorre;
    private JMenuItem mnitmReportes;
    private JMenuItem mnitmCerrarSesion;
    private JMenuItem mnitmSalir;
    // End of variables declaration
}
