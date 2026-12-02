/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Administrador;
import clases.AsesorInmobiliario;
import clases.Empleado;
import clases.IngenieroResidente;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import utilitario.Sistema;
import utilitario.Validacion;

/**
 *
 * @author Lee
 */
public class frmMantenimientoEmpleados extends javax.swing.JFrame {
    private DefaultTableModel modelo;

    public frmMantenimientoEmpleados() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Usuario");
        modelo.addColumn("Rol");
        modelo.addColumn("CIP");
        modelo.addColumn("Proyecto");
        tbEmpleado.setModel(modelo);
        
        cargarProyectos();
        listarEmpleados();
        habilitarDatosIngeniero();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    void cargarProyectos(){
        cboProyecto.removeAllItems();
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            cboProyecto.addItem(Sistema.gestionProyecto.obtenerProyectos()[i].getCodigo());
        }
    }
    
    void listarEmpleados(){
        modelo.setNumRows(0);
        for (int i = 0; i < Sistema.gestionEmpleado.obtenerTotalEmpleados(); i++) {
            Empleado empleado = Sistema.gestionEmpleado.obtenerEmpleados()[i];
            String cip = "";
            String proyecto = "";
            if(empleado instanceof IngenieroResidente){
                cip = ((IngenieroResidente) empleado).getCip();
                proyecto = ((IngenieroResidente) empleado).getCodigoProyecto();
            }
            Object[] fila = {
                empleado.getDni(),
                empleado.getNombres(),
                empleado.getApellidos(),
                empleado.getUsuario(),
                empleado.getRol(),
                cip,
                proyecto
            };
            modelo.addRow(fila);
        }
    }
    
    void limpiar(){
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtContrasena.setText("");
        txtCip.setText("");
        cboRol.setSelectedIndex(0);
        txtDni.setEditable(true);
        txtDni.requestFocus();
    }
    
    void habilitarDatosIngeniero(){
        boolean esIngeniero = cboRol.getSelectedItem().toString().equals("Ingeniero Residente");
        txtCip.setEnabled(esIngeniero);
        cboProyecto.setEnabled(esIngeniero);
    }
    
    //Valida el formulario; devuelve el mensaje de error o null si todo esta bien
    String validarFormulario(){
        if(!Validacion.esDni(txtDni.getText())){
            return "El DNI debe tener 8 digitos";
        }
        if(Validacion.esVacio(txtNombres.getText()) || Validacion.esVacio(txtApellidos.getText())){
            return "Ingrese nombres y apellidos";
        }
        if(Validacion.esVacio(txtUsuario.getText()) || Validacion.esVacio(txtContrasena.getText())){
            return "Ingrese usuario y contrasena";
        }
        if(cboRol.getSelectedItem().toString().equals("Ingeniero Residente")){
            if(Validacion.esVacio(txtCip.getText())){
                return "Ingrese el numero de colegiatura (CIP) del ingeniero";
            }
            if(cboProyecto.getSelectedItem() == null){
                return "Seleccione el proyecto a cargo del ingeniero";
            }
        }
        return null;
    }
    
    //Crea el objeto segun el rol elegido: la variable es Empleado, el objeto es la subclase
    Empleado crearEmpleado(){
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText().trim();
        String rol = cboRol.getSelectedItem().toString();
        
        Empleado empleado;
        if(rol.equals("Administrador")){
            empleado = new Administrador(dni, nombres, apellidos, usuario, contrasena);
        }else if(rol.equals("Asesor Inmobiliario")){
            empleado = new AsesorInmobiliario(dni, nombres, apellidos, usuario, contrasena);
        }else{
            empleado = new IngenieroResidente(txtCip.getText().trim(), cboProyecto.getSelectedItem().toString(),
                    dni, nombres, apellidos, usuario, contrasena);
        }
        return empleado;
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblDni = new JLabel("DNI");
        lblNombres = new JLabel("Nombres");
        lblApellidos = new JLabel("Apellidos");
        lblUsuario = new JLabel("Usuario");
        lblContrasena = new JLabel("Contrasena");
        lblRol = new JLabel("Rol");
        lblCip = new JLabel("CIP");
        lblProyecto = new JLabel("Proyecto a cargo");
        txtDni = new JTextField();
        txtNombres = new JTextField();
        txtApellidos = new JTextField();
        txtUsuario = new JTextField();
        txtContrasena = new JTextField();
        txtCip = new JTextField();
        cboRol = new JComboBox<>(new String[]{"Administrador", "Asesor Inmobiliario", "Ingeniero Residente"});
        cboProyecto = new JComboBox<>();
        btnBuscar = new JButton("Buscar");
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        tbEmpleado = new JTable();
        jScrollPane1 = new JScrollPane(tbEmpleado);

        setTitle(".: Gestion de Personal :.");
        getContentPane().setLayout(null);
        
        agregar(lblDni, 30, 20, 100, 25);
        agregar(txtDni, 140, 20, 120, 25);
        agregar(btnBuscar, 270, 20, 90, 25);
        agregar(lblNombres, 30, 55, 100, 25);
        agregar(txtNombres, 140, 55, 220, 25);
        agregar(lblApellidos, 30, 90, 100, 25);
        agregar(txtApellidos, 140, 90, 220, 25);
        agregar(lblUsuario, 400, 20, 100, 25);
        agregar(txtUsuario, 510, 20, 160, 25);
        agregar(lblContrasena, 400, 55, 100, 25);
        agregar(txtContrasena, 510, 55, 160, 25);
        agregar(lblRol, 400, 90, 100, 25);
        agregar(cboRol, 510, 90, 160, 25);
        agregar(lblCip, 30, 125, 100, 25);
        agregar(txtCip, 140, 125, 120, 25);
        agregar(lblProyecto, 400, 125, 110, 25);
        agregar(cboProyecto, 510, 125, 160, 25);
        agregar(btnRegistrar, 110, 170, 110, 30);
        agregar(btnActualizar, 230, 170, 110, 30);
        agregar(btnEliminar, 350, 170, 110, 30);
        agregar(btnLimpiar, 470, 170, 110, 30);
        
        btnBuscar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        btnRegistrar.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        btnActualizar.setIcon(utilitario.Tema.icono("btn_editar.png"));
        btnEliminar.setIcon(utilitario.Tema.icono("btn_eliminar.png"));
        btnLimpiar.setIcon(utilitario.Tema.icono("btn_limpiar.png"));
        agregar(jScrollPane1, 30, 220, 640, 240);

        cboRol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                habilitarDatosIngeniero();
            }
        });
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiar();
            }
        });
        tbEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                navegar();
            }
        });

        setSize(720, 520);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        //Mensajes precisos de por que no se registra
        if(Sistema.gestionEmpleado.buscarPorDni(txtDni.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "Ya existe un empleado con el DNI " + txtDni.getText().trim());
            return;
        }
        if(Sistema.gestionEmpleado.buscarPorUsuario(txtUsuario.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "El usuario " + txtUsuario.getText().trim() + " ya esta en uso");
            return;
        }
        
        Empleado empleado = crearEmpleado();
        if(Sistema.gestionEmpleado.registrar(empleado)){
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado registrado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar el empleado");
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        Empleado empleado = crearEmpleado();
        if(Sistema.gestionEmpleado.actualizar(empleado)){
            listarEmpleados();
            JOptionPane.showMessageDialog(this, "Empleado actualizado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo actualizar: el DNI no existe o el usuario ya lo usa otro empleado");
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        String dni = txtDni.getText().trim();
        if(Sistema.empleadoActual != null && Sistema.empleadoActual.getDni().equals(dni)){
            JOptionPane.showMessageDialog(this, "No puede eliminar su propio usuario mientras tiene la sesion abierta");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "Desea eliminar al empleado " + dni + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if(respuesta != JOptionPane.YES_OPTION){
            return;
        }
        if(Sistema.gestionEmpleado.eliminar(dni)){
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado eliminado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el empleado");
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        Empleado empleado = Sistema.gestionEmpleado.buscarPorDni(txtDni.getText().trim());
        if(empleado != null){
            mostrar(empleado);
        }else{
            limpiar();
            JOptionPane.showMessageDialog(this, "No se encontro el empleado");
        }
    }
    
    void mostrar(Empleado empleado){
        txtDni.setText(empleado.getDni());
        txtNombres.setText(empleado.getNombres());
        txtApellidos.setText(empleado.getApellidos());
        txtUsuario.setText(empleado.getUsuario());
        txtContrasena.setText(empleado.getContrasena());
        cboRol.setSelectedItem(empleado.getRol());
        txtCip.setText("");
        if(empleado instanceof IngenieroResidente){
            txtCip.setText(((IngenieroResidente) empleado).getCip());
            cboProyecto.setSelectedItem(((IngenieroResidente) empleado).getCodigoProyecto());
        }
        //El DNI identifica al empleado: no se cambia al actualizar
        txtDni.setEditable(false);
    }
    
    void navegar(){
        int fila = tbEmpleado.getSelectedRow();
        if(fila >= 0){
            mostrar(Sistema.gestionEmpleado.buscarPorDni("" + tbEmpleado.getValueAt(fila, 0)));
        }
    }

    // Variables declaration
    private JButton btnActualizar;
    private JButton btnBuscar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnRegistrar;
    private JComboBox<String> cboProyecto;
    private JComboBox<String> cboRol;
    private JScrollPane jScrollPane1;
    private JLabel lblApellidos;
    private JLabel lblCip;
    private JLabel lblContrasena;
    private JLabel lblDni;
    private JLabel lblNombres;
    private JLabel lblProyecto;
    private JLabel lblRol;
    private JLabel lblUsuario;
    private JTable tbEmpleado;
    private JTextField txtApellidos;
    private JTextField txtCip;
    private JTextField txtContrasena;
    private JTextField txtDni;
    private JTextField txtNombres;
    private JTextField txtUsuario;
    // End of variables declaration
}
