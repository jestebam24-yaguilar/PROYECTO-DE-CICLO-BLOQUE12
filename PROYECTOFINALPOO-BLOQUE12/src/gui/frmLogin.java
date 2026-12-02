/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Empleado;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;
import utilitario.Sistema;
import utilitario.Validacion;

/**
 *
 * @author Lee
 */
public class frmLogin extends javax.swing.JFrame {
    private int intentos = 0;

    public frmLogin() {
        initComponents();
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblTitulo = new JLabel("SISTEMA CONSTRUCTORA E INMOBILIARIA");
        lblUsuario = new JLabel("Usuario");
        lblContrasena = new JLabel("Contrasena");
        txtUsuario = new JTextField();
        txtContrasena = new JPasswordField();
        btnIngresar = new JButton("Ingresar");
        btnSalir = new JButton("Salir");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: Inicio de Sesion :.");
        getContentPane().setLayout(null);
        
        lblTitulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        agregar(lblTitulo, 40, 20, 340, 25);
        agregar(lblUsuario, 50, 70, 90, 25);
        agregar(txtUsuario, 150, 70, 190, 25);
        agregar(lblContrasena, 50, 110, 90, 25);
        agregar(txtContrasena, 150, 110, 190, 25);
        agregar(btnIngresar, 90, 160, 110, 30);
        agregar(btnSalir, 220, 160, 110, 30);
        
        btnIngresar.setIcon(utilitario.Tema.icono("btn_ingresar.png"));
        btnSalir.setIcon(utilitario.Tema.icono("cerrar.png"));

        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        //Enter en la contrasena tambien ingresa
        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                System.exit(0);
            }
        });

        setSize(430, 260);
        setResizable(false);
    }

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());
        
        if(Validacion.esVacio(usuario) || Validacion.esVacio(contrasena)){
            JOptionPane.showMessageDialog(this, "Ingrese usuario y contrasena");
            return;
        }
        
        Empleado empleado = Sistema.gestionEmpleado.validarAcceso(usuario, contrasena);
        if(empleado == null){
            intentos++;
            txtContrasena.setText("");
            JOptionPane.showMessageDialog(this, "Acceso denegado: usuario o contrasena incorrectos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            if(intentos == 3){
                JOptionPane.showMessageDialog(this, "Supero los 3 intentos. El sistema se cerrara");
                System.exit(0);
            }
            return;
        }
        
        //Guardamos quien inicio sesion para habilitar su menu segun el rol
        Sistema.empleadoActual = empleado;
        JOptionPane.showMessageDialog(this, "Bienvenido " + empleado.getNombreCompleto()
                + " (" + empleado.getRol() + ")");
        frmPrincipal frm = new frmPrincipal();
        frm.setExtendedState(MAXIMIZED_BOTH);
        frm.setVisible(true);
        this.dispose();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        utilitario.Tema.aplicar();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                frmLogin frm = new frmLogin();
                frm.setLocationRelativeTo(null);
                frm.setVisible(true);
            }
        });
    }

    // Variables declaration
    private JButton btnIngresar;
    private JButton btnSalir;
    private JLabel lblContrasena;
    private JLabel lblTitulo;
    private JLabel lblUsuario;
    private JPasswordField txtContrasena;
    private JTextField txtUsuario;
    // End of variables declaration
}
