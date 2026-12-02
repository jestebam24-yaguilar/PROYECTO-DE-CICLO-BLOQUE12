/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Adicional;
import clases.Paquete;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import utilitario.Sistema;
import utilitario.Validacion;

/**
 *
 * @author Antonio
 */
public class frmAdicionales extends javax.swing.JFrame{
     private DefaultTableModel modeloAdicional;
    private DefaultTableModel modeloPaquete;
    //Adicionales elegidos para el paquete que se esta armando
    private Adicional[] seleccionados = new Adicional[10];
    private int totalSeleccionados = 0;

    public frmAdicionales() {
        initComponents();
        modeloAdicional = new DefaultTableModel();
        modeloAdicional.addColumn("Codigo");
        modeloAdicional.addColumn("Nombre");
        modeloAdicional.addColumn("Precio");
        modeloAdicional.addColumn("Disponibles");
        tbAdicional.setModel(modeloAdicional);
        
        modeloPaquete = new DefaultTableModel();
        modeloPaquete.addColumn("Codigo");
        modeloPaquete.addColumn("Paquete");
        modeloPaquete.addColumn("Incluye");
        modeloPaquete.addColumn("Precio normal");
        modeloPaquete.addColumn("Precio promocional");
        modeloPaquete.addColumn("Hay stock");
        tbPaquete.setModel(modeloPaquete);
        
        cargarProyectos();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    void cargarProyectos(){
        cboProyecto.removeAllItems();
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            cboProyecto.addItem(Sistema.gestionProyecto.obtenerProyectos()[i].getCodigo());
        }
    }
    
    String proyectoSeleccionado(){
        if(cboProyecto.getSelectedItem() == null){
            return "";
        }
        return cboProyecto.getSelectedItem().toString();
    }
    
    void cambiarProyecto(){
        listarAdicionales();
        listarPaquetes();
        limpiarPaquete();
    }
    
    void listarAdicionales(){
        modeloAdicional.setNumRows(0);
        cboAdicional.removeAllItems();
        for (int i = 0; i < Sistema.gestionAdicional.obtenerTotalAdicionales(); i++) {
            Adicional adicional = Sistema.gestionAdicional.obtenerAdicionales()[i];
            if(!adicional.getCodigoProyecto().equals(proyectoSeleccionado())){
                continue;
            }
            Object[] fila = {adicional.getCodigo(), adicional.getNombre(),
                Validacion.moneda(adicional.getPrecio()), adicional.getCantidadDisponible()};
            modeloAdicional.addRow(fila);
            cboAdicional.addItem(adicional.getCodigo() + " - " + adicional.getNombre());
        }
    }
    
    void listarPaquetes(){
        modeloPaquete.setNumRows(0);
        for (int i = 0; i < Sistema.gestionAdicional.obtenerTotalPaquetes(); i++) {
            Paquete paquete = Sistema.gestionAdicional.obtenerPaquetes()[i];
            if(!paquete.getCodigoProyecto().equals(proyectoSeleccionado())){
                continue;
            }
            String stock;
            if(paquete.hayStock()){
                stock = "Si";
            }else{
                stock = "No";
            }
            Object[] fila = {paquete.getCodigo(), paquete.getNombre(), paquete.obtenerNombresAdicionales(),
                Validacion.moneda(paquete.calcularPrecioNormal()), Validacion.moneda(paquete.getPrecioPromocional()), stock};
            modeloPaquete.addRow(fila);
        }
    }
    
    void limpiarAdicional(){
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
        txtCodigo.setEditable(true);
        txtCodigo.requestFocus();
    }
    
    void limpiarPaquete(){
        txtCodigoPaquete.setText("");
        txtNombrePaquete.setText("");
        txtPrecioPaquete.setText("");
        totalSeleccionados = 0;
        lblContenido.setText("Incluye: (ninguno)");
    }
    
    String validarAdicional(){
        if(Validacion.esVacio(txtCodigo.getText()) || Validacion.esVacio(txtNombre.getText())){
            return "Ingrese codigo y nombre del adicional";
        }
        if(!Validacion.esDecimal(txtPrecio.getText()) || Double.parseDouble(txtPrecio.getText().trim()) <= 0){
            return "Ingrese un precio valido";
        }
        if(!Validacion.esEntero(txtCantidad.getText()) || Integer.parseInt(txtCantidad.getText().trim()) < 0){
            return "Ingrese la cantidad disponible (numero entero)";
        }
        return null;
    }
    
    Adicional crearAdicional(){
        return new Adicional(txtCodigo.getText().trim().toUpperCase(), txtNombre.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()), proyectoSeleccionado(),
                Integer.parseInt(txtCantidad.getText().trim()));
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblProyecto = new JLabel("Proyecto");
        cboProyecto = new JComboBox<>();
        lblTituloAdicional = new JLabel("ADICIONALES");
        lblCodigo = new JLabel("Codigo");
        lblNombre = new JLabel("Nombre");
        lblPrecio = new JLabel("Precio");
        lblCantidad = new JLabel("Cantidad disponible");
        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtCantidad = new JTextField();
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        tbAdicional = new JTable();
        jScrollPane1 = new JScrollPane(tbAdicional);
        jSeparator1 = new JSeparator();
        lblTituloPaquete = new JLabel("PAQUETES PROMOCIONALES");
        lblCodigoPaquete = new JLabel("Codigo");
        lblNombrePaquete = new JLabel("Nombre");
        lblPrecioPaquete = new JLabel("Precio promocional");
        txtCodigoPaquete = new JTextField();
        txtNombrePaquete = new JTextField();
        txtPrecioPaquete = new JTextField();
        cboAdicional = new JComboBox<>();
        btnAgregarAlPaquete = new JButton("Agregar al paquete");
        lblContenido = new JLabel("Incluye: (ninguno)");
        btnRegistrarPaquete = new JButton("Registrar paquete");
        btnEliminarPaquete = new JButton("Eliminar paquete");
        btnLimpiarPaquete = new JButton("Limpiar");
        tbPaquete = new JTable();
        jScrollPane2 = new JScrollPane(tbPaquete);

        setTitle(".: Adicionales y Paquetes :.");
        getContentPane().setLayout(null);
        
        agregar(lblProyecto, 30, 15, 80, 25);
        agregar(cboProyecto, 110, 15, 100, 25);
        lblTituloAdicional.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        agregar(lblTituloAdicional, 30, 50, 200, 25);
        agregar(lblCodigo, 30, 80, 60, 25);
        agregar(txtCodigo, 90, 80, 80, 25);
        agregar(lblNombre, 190, 80, 60, 25);
        agregar(txtNombre, 250, 80, 180, 25);
        agregar(lblPrecio, 450, 80, 50, 25);
        agregar(txtPrecio, 500, 80, 90, 25);
        agregar(lblCantidad, 610, 80, 120, 25);
        agregar(txtCantidad, 730, 80, 60, 25);
        agregar(btnRegistrar, 190, 115, 105, 28);
        agregar(btnActualizar, 305, 115, 105, 28);
        agregar(btnEliminar, 420, 115, 105, 28);
        agregar(btnLimpiar, 535, 115, 105, 28);
        agregar(jScrollPane1, 30, 150, 760, 130);
        agregar(jSeparator1, 30, 292, 760, 5);
        lblTituloPaquete.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        agregar(lblTituloPaquete, 30, 300, 250, 25);
        agregar(lblCodigoPaquete, 30, 330, 60, 25);
        agregar(txtCodigoPaquete, 90, 330, 80, 25);
        agregar(lblNombrePaquete, 190, 330, 60, 25);
        agregar(txtNombrePaquete, 250, 330, 180, 25);
        agregar(lblPrecioPaquete, 450, 330, 120, 25);
        agregar(txtPrecioPaquete, 570, 330, 100, 25);
        agregar(cboAdicional, 30, 365, 250, 25);
        agregar(btnAgregarAlPaquete, 290, 365, 150, 25);
        agregar(lblContenido, 450, 365, 340, 25);
        agregar(btnRegistrarPaquete, 190, 400, 145, 28);
        agregar(btnEliminarPaquete, 345, 400, 145, 28);
        agregar(btnLimpiarPaquete, 500, 400, 105, 28);
        btnRegistrar.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        btnEliminar.setIcon(utilitario.Tema.icono("btn_eliminar.png"));
        btnLimpiar.setIcon(utilitario.Tema.icono("btn_limpiar.png"));
        btnEliminarPaquete.setIcon(utilitario.Tema.icono("btn_eliminar.png"));
        btnLimpiarPaquete.setIcon(utilitario.Tema.icono("btn_limpiar.png"));
        agregar(jScrollPane2, 30, 435, 760, 120);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarProyecto();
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
                limpiarAdicional();
            }
        });
        tbAdicional.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                navegar();
            }
        });
        btnAgregarAlPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarAlPaqueteActionPerformed(evt);
            }
        });
        btnRegistrarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPaqueteActionPerformed(evt);
            }
        });
        btnEliminarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPaqueteActionPerformed(evt);
            }
        });
        btnLimpiarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarPaquete();
            }
        });

        setSize(830, 610);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarAdicional();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        if(Sistema.gestionAdicional.buscarAdicional(proyectoSeleccionado(), txtCodigo.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "Ya existe el adicional " + txtCodigo.getText().trim()
                    + " en el proyecto " + proyectoSeleccionado());
            return;
        }
        if(Sistema.gestionAdicional.registrarAdicional(crearAdicional())){
            listarAdicionales();
            limpiarAdicional();
            JOptionPane.showMessageDialog(this, "Adicional registrado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar el adicional");
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarAdicional();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        if(Sistema.gestionAdicional.actualizarAdicional(crearAdicional())){
            listarAdicionales();
            listarPaquetes();
            JOptionPane.showMessageDialog(this, "Adicional actualizado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el adicional");
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtCodigo.getText().trim();
        int respuesta = JOptionPane.showConfirmDialog(this, "Desea eliminar el adicional " + codigo + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if(respuesta != JOptionPane.YES_OPTION){
            return;
        }
        if(Sistema.gestionAdicional.eliminarAdicional(proyectoSeleccionado(), codigo)){
            listarAdicionales();
            limpiarAdicional();
            JOptionPane.showMessageDialog(this, "Adicional eliminado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo eliminar: no existe o forma parte de un paquete");
        }
    }
    
    void navegar(){
        int fila = tbAdicional.getSelectedRow();
        if(fila < 0){
            return;
        }
        Adicional adicional = Sistema.gestionAdicional.buscarAdicional(proyectoSeleccionado(),
                "" + tbAdicional.getValueAt(fila, 0));
        txtCodigo.setText(adicional.getCodigo());
        txtNombre.setText(adicional.getNombre());
        txtPrecio.setText("" + adicional.getPrecio());
        txtCantidad.setText("" + adicional.getCantidadDisponible());
        txtCodigo.setEditable(false);
    }
    
    private void btnAgregarAlPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        if(cboAdicional.getSelectedItem() == null){
            JOptionPane.showMessageDialog(this, "El proyecto no tiene adicionales registrados");
            return;
        }
        if(totalSeleccionados == seleccionados.length){
            JOptionPane.showMessageDialog(this, "El paquete ya tiene el maximo de 10 adicionales");
            return;
        }
        //El combo muestra "codigo - nombre": nos quedamos con el codigo
        String codigo = cboAdicional.getSelectedItem().toString().split(" - ")[0];
        seleccionados[totalSeleccionados] = Sistema.gestionAdicional.buscarAdicional(proyectoSeleccionado(), codigo);
        totalSeleccionados++;
        
        String texto = "Incluye: ";
        for (int i = 0; i < totalSeleccionados; i++) {
            if(i > 0){
                texto = texto + ", ";
            }
            texto = texto + seleccionados[i].getNombre();
        }
        lblContenido.setText(texto);
    }

    private void btnRegistrarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        if(Validacion.esVacio(txtCodigoPaquete.getText()) || Validacion.esVacio(txtNombrePaquete.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese codigo y nombre del paquete");
            return;
        }
        if(!Validacion.esDecimal(txtPrecioPaquete.getText()) || Double.parseDouble(txtPrecioPaquete.getText().trim()) <= 0){
            JOptionPane.showMessageDialog(this, "Ingrese el precio promocional");
            return;
        }
        if(totalSeleccionados == 0){
            JOptionPane.showMessageDialog(this, "Agregue al menos un adicional al paquete");
            return;
        }
        if(Sistema.gestionAdicional.buscarPaquete(txtCodigoPaquete.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "Ya existe un paquete con el codigo " + txtCodigoPaquete.getText().trim());
            return;
        }
        Paquete paquete = new Paquete(txtCodigoPaquete.getText().trim().toUpperCase(), txtNombrePaquete.getText().trim(),
                proyectoSeleccionado(), Double.parseDouble(txtPrecioPaquete.getText().trim()));
        for (int i = 0; i < totalSeleccionados; i++) {
            paquete.agregarAdicional(seleccionados[i]);
        }
        if(Sistema.gestionAdicional.registrarPaquete(paquete)){
            listarPaquetes();
            limpiarPaquete();
            JOptionPane.showMessageDialog(this, "Paquete registrado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar el paquete");
        }
    }

    private void btnEliminarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tbPaquete.getSelectedRow();
        if(fila < 0){
            JOptionPane.showMessageDialog(this, "Seleccione un paquete de la tabla");
            return;
        }
        String codigo = "" + tbPaquete.getValueAt(fila, 0);
        if(Sistema.gestionAdicional.eliminarPaquete(codigo)){
            listarPaquetes();
            JOptionPane.showMessageDialog(this, "Paquete eliminado con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el paquete");
        }
    }

    // Variables declaration
    private JButton btnActualizar;
    private JButton btnAgregarAlPaquete;
    private JButton btnEliminar;
    private JButton btnEliminarPaquete;
    private JButton btnLimpiar;
    private JButton btnLimpiarPaquete;
    private JButton btnRegistrar;
    private JButton btnRegistrarPaquete;
    private JComboBox<String> cboAdicional;
    private JComboBox<String> cboProyecto;
    private JScrollPane jScrollPane1;
    private JScrollPane jScrollPane2;
    private JSeparator jSeparator1;
    private JLabel lblCantidad;
    private JLabel lblCodigo;
    private JLabel lblCodigoPaquete;
    private JLabel lblContenido;
    private JLabel lblNombre;
    private JLabel lblNombrePaquete;
    private JLabel lblPrecio;
    private JLabel lblPrecioPaquete;
    private JLabel lblProyecto;
    private JLabel lblTituloAdicional;
    private JLabel lblTituloPaquete;
    private JTable tbAdicional;
    private JTable tbPaquete;
    private JTextField txtCantidad;
    private JTextField txtCodigo;
    private JTextField txtCodigoPaquete;
    private JTextField txtNombre;
    private JTextField txtNombrePaquete;
    private JTextField txtPrecio;
    private JTextField txtPrecioPaquete;
    // End of variables declaration
}
