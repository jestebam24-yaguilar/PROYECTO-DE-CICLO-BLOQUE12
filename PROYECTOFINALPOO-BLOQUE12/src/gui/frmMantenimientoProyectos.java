/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Proyecto;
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
 * @author Antonio
 */
public class frmMantenimientoProyectos extends javax.swing.JFrame {
 private DefaultTableModel modelo;

    public frmMantenimientoProyectos() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Condominio");
        modelo.addColumn("Direccion");
        modelo.addColumn("Distrito");
        modelo.addColumn("Torres");
        modelo.addColumn("Pisos");
        modelo.addColumn("Entrega estimada");
        modelo.addColumn("Unidades");
        tbProyecto.setModel(modelo);
        
        listarProyectos();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    void listarProyectos(){
        modelo.setNumRows(0);
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            Proyecto proyecto = Sistema.gestionProyecto.obtenerProyectos()[i];
            Object[] fila = {
                proyecto.getCodigo(),
                proyecto.getNombre(),
                proyecto.getDireccion(),
                proyecto.getDistrito(),
                proyecto.getCantidadTorres(),
                proyecto.getCantidadPisos(),
                proyecto.getFechaEntrega(),
                Sistema.gestionUnidad.contarPorProyecto(proyecto.getCodigo())
            };
            modelo.addRow(fila);
        }
    }
    
    void limpiar(){
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTorres.setText("");
        txtPisos.setText("");
        txtFechaEntrega.setText("");
        txtCodigo.setEditable(true);
        txtTorres.setEditable(true);
        txtCodigo.requestFocus();
    }
    
    String validarFormulario(){
        if(Validacion.esVacio(txtCodigo.getText()) || Validacion.esVacio(txtNombre.getText())
                || Validacion.esVacio(txtDireccion.getText())){
            return "Ingrese codigo, nombre del condominio y direccion";
        }
        if(!Validacion.esEntero(txtTorres.getText()) || Integer.parseInt(txtTorres.getText().trim()) < 1
                || Integer.parseInt(txtTorres.getText().trim()) > 10){
            return "La cantidad de torres debe ser un numero entre 1 y 10";
        }
        if(!Validacion.esEntero(txtPisos.getText()) || Integer.parseInt(txtPisos.getText().trim()) < 1
                || Integer.parseInt(txtPisos.getText().trim()) > 40){
            return "La cantidad de pisos debe ser un numero entre 1 y 40";
        }
        if(!Validacion.esFecha(txtFechaEntrega.getText())){
            return "Ingrese la fecha de entrega con formato aaaa-mm-dd (ej. 2027-12-15)";
        }
        return null;
    }
    
    Proyecto crearProyecto(){
        return new Proyecto(txtCodigo.getText().trim().toUpperCase(), txtNombre.getText().trim(),
                txtDireccion.getText().trim(), cboDistrito.getSelectedItem().toString(),
                Integer.parseInt(txtTorres.getText().trim()), Integer.parseInt(txtPisos.getText().trim()),
                Validacion.convertirFecha(txtFechaEntrega.getText()));
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblCodigo = new JLabel("Codigo");
        lblNombre = new JLabel("Condominio");
        lblDireccion = new JLabel("Direccion");
        lblDistrito = new JLabel("Distrito");
        lblTorres = new JLabel("Torres");
        lblPisos = new JLabel("Pisos");
        lblFechaEntrega = new JLabel("Entrega (aaaa-mm-dd)");
        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtDireccion = new JTextField();
        cboDistrito = new JComboBox<>(new String[]{"Surco", "San Miguel", "Jesus Maria"});
        txtTorres = new JTextField();
        txtPisos = new JTextField();
        txtFechaEntrega = new JTextField();
        btnBuscar = new JButton("Buscar");
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        tbProyecto = new JTable();
        jScrollPane1 = new JScrollPane(tbProyecto);

        setTitle(".: Gestion de Proyectos :.");
        getContentPane().setLayout(null);
        
        agregar(lblCodigo, 30, 20, 120, 25);
        agregar(txtCodigo, 160, 20, 100, 25);
        agregar(btnBuscar, 270, 20, 90, 25);
        agregar(lblNombre, 30, 55, 120, 25);
        agregar(txtNombre, 160, 55, 250, 25);
        agregar(lblDireccion, 30, 90, 120, 25);
        agregar(txtDireccion, 160, 90, 250, 25);
        agregar(lblDistrito, 440, 20, 140, 25);
        agregar(cboDistrito, 590, 20, 150, 25);
        agregar(lblTorres, 440, 55, 140, 25);
        agregar(txtTorres, 590, 55, 60, 25);
        agregar(lblPisos, 440, 90, 140, 25);
        agregar(txtPisos, 590, 90, 60, 25);
        agregar(lblFechaEntrega, 440, 125, 150, 25);
        agregar(txtFechaEntrega, 590, 125, 150, 25);
        agregar(btnRegistrar, 150, 170, 110, 30);
        agregar(btnActualizar, 270, 170, 110, 30);
        agregar(btnEliminar, 390, 170, 110, 30);
        agregar(btnLimpiar, 510, 170, 110, 30);
        btnBuscar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        btnRegistrar.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        btnActualizar.setIcon(utilitario.Tema.icono("btn_editar.png"));
        btnEliminar.setIcon(utilitario.Tema.icono("btn_eliminar.png"));
        btnLimpiar.setIcon(utilitario.Tema.icono("btn_limpiar.png"));
        agregar(jScrollPane1, 30, 220, 760, 230);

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
        tbProyecto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                navegar();
            }
        });

        setSize(830, 510);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        if(Sistema.gestionProyecto.buscarPorCodigo(txtCodigo.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "Ya existe un proyecto con el codigo " + txtCodigo.getText().trim());
            return;
        }
        if(Sistema.gestionProyecto.registrar(crearProyecto())){
            listarProyectos();
            limpiar();
            JOptionPane.showMessageDialog(this, "Proyecto registrado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar el proyecto");
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        Proyecto actual = Sistema.gestionProyecto.buscarPorCodigo(txtCodigo.getText().trim());
        if(actual != null && actual.getCantidadTorres() != Integer.parseInt(txtTorres.getText().trim())){
            JOptionPane.showMessageDialog(this, "La cantidad de torres no se puede modificar");
            return;
        }
        if(Sistema.gestionProyecto.actualizar(crearProyecto())){
            listarProyectos();
            JOptionPane.showMessageDialog(this, "Proyecto actualizado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el proyecto");
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtCodigo.getText().trim();
        if(Sistema.gestionUnidad.contarPorProyecto(codigo) > 0){
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el proyecto tiene unidades registradas");
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "Desea eliminar el proyecto " + codigo + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if(respuesta != JOptionPane.YES_OPTION){
            return;
        }
        if(Sistema.gestionProyecto.eliminar(codigo)){
            listarProyectos();
            limpiar();
            JOptionPane.showMessageDialog(this, "Proyecto eliminado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el proyecto");
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        Proyecto proyecto = Sistema.gestionProyecto.buscarPorCodigo(txtCodigo.getText().trim());
        if(proyecto != null){
            mostrar(proyecto);
        }else{
            limpiar();
            JOptionPane.showMessageDialog(this, "No se encontro el proyecto");
        }
    }
    
    void mostrar(Proyecto proyecto){
        txtCodigo.setText(proyecto.getCodigo());
        txtNombre.setText(proyecto.getNombre());
        txtDireccion.setText(proyecto.getDireccion());
        cboDistrito.setSelectedItem(proyecto.getDistrito());
        txtTorres.setText("" + proyecto.getCantidadTorres());
        txtPisos.setText("" + proyecto.getCantidadPisos());
        txtFechaEntrega.setText(proyecto.getFechaEntrega().toString());
        txtCodigo.setEditable(false);
        txtTorres.setEditable(false);
    }
    
    void navegar(){
        int fila = tbProyecto.getSelectedRow();
        if(fila >= 0){
            mostrar(Sistema.gestionProyecto.buscarPorCodigo("" + tbProyecto.getValueAt(fila, 0)));
        }
    }

    // Variables declaration
    private JButton btnActualizar;
    private JButton btnBuscar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnRegistrar;
    private JComboBox<String> cboDistrito;
    private JScrollPane jScrollPane1;
    private JLabel lblCodigo;
    private JLabel lblDireccion;
    private JLabel lblDistrito;
    private JLabel lblFechaEntrega;
    private JLabel lblNombre;
    private JLabel lblPisos;
    private JLabel lblTorres;
    private JTable tbProyecto;
    private JTextField txtCodigo;
    private JTextField txtDireccion;
    private JTextField txtFechaEntrega;
    private JTextField txtNombre;
    private JTextField txtPisos;
    private JTextField txtTorres;
    // End of variables declaration
}
