/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Duplex;
import clases.Flat;
import clases.Penthouse;
import clases.Proyecto;
import clases.UnidadInmobiliaria;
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
public class frmMantenimientoUnidades extends javax.swing.JFrame{
     private DefaultTableModel modelo;

    public frmMantenimientoUnidades() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Tipo");
        modelo.addColumn("Torre");
        modelo.addColumn("Piso");
        modelo.addColumn("Area techada");
        modelo.addColumn("Area libre");
        modelo.addColumn("Dorm.");
        modelo.addColumn("Vista");
        modelo.addColumn("Precio m2");
        modelo.addColumn("Precio");
        modelo.addColumn("Estado");
        tbUnidad.setModel(modelo);
        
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
    
    //Al cambiar de proyecto se cargan sus torres y sus unidades
    void cambiarProyecto(){
        cboTorre.removeAllItems();
        Proyecto proyecto = Sistema.gestionProyecto.buscarPorCodigo(proyectoSeleccionado());
        if(proyecto != null){
            for (int i = 0; i < proyecto.getCantidadTorres(); i++) {
                cboTorre.addItem(proyecto.nombreTorre(i));
            }
            lblInfoProyecto.setText(proyecto.getNombre() + " - " + proyecto.getCantidadPisos() + " pisos");
        }
        listarUnidades();
    }
    
    void listarUnidades(){
        modelo.setNumRows(0);
        for (int i = 0; i < Sistema.gestionUnidad.obtenerTotalUnidades(); i++) {
            UnidadInmobiliaria unidad = Sistema.gestionUnidad.obtenerUnidades()[i];
            if(!unidad.getCodigoProyecto().equals(proyectoSeleccionado())){
                continue;
            }
            Object[] fila = {
                unidad.getCodigo(),
                unidad.getTipo(),
                unidad.getTorre(),
                unidad.getPiso(),
                unidad.getAreaTechada(),
                unidad.getAreaLibre(),
                unidad.getDormitorios(),
                unidad.getVista(),
                unidad.getPrecioM2(),
                Validacion.moneda(unidad.calcularPrecio()),
                unidad.getEstado()
            };
            modelo.addRow(fila);
        }
    }
    
    void limpiar(){
        txtCodigo.setText("");
        txtPiso.setText("");
        txtAreaTechada.setText("");
        txtAreaLibre.setText("0");
        txtDormitorios.setText("");
        txtPrecioM2.setText("");
        cboTipo.setSelectedIndex(0);
        cboVista.setSelectedIndex(0);
        txtCodigo.setEditable(true);
        txtCodigo.requestFocus();
    }
    
    String validarFormulario(){
        Proyecto proyecto = Sistema.gestionProyecto.buscarPorCodigo(proyectoSeleccionado());
        if(proyecto == null){
            return "Seleccione un proyecto";
        }
        if(Validacion.esVacio(txtCodigo.getText())){
            return "Ingrese el codigo de la unidad";
        }
        if(!Validacion.esEntero(txtPiso.getText()) || Integer.parseInt(txtPiso.getText().trim()) < 1
                || Integer.parseInt(txtPiso.getText().trim()) > proyecto.getCantidadPisos()){
            return "El piso debe estar entre 1 y " + proyecto.getCantidadPisos();
        }
        if(!Validacion.esDecimal(txtAreaTechada.getText()) || Double.parseDouble(txtAreaTechada.getText().trim()) <= 0){
            return "Ingrese un area techada valida";
        }
        if(!Validacion.esDecimal(txtAreaLibre.getText()) || Double.parseDouble(txtAreaLibre.getText().trim()) < 0){
            return "Ingrese un area libre valida (0 si no tiene)";
        }
        if(!Validacion.esEntero(txtDormitorios.getText()) || Integer.parseInt(txtDormitorios.getText().trim()) < 1){
            return "Ingrese el numero de dormitorios";
        }
        if(!Validacion.esDecimal(txtPrecioM2.getText()) || Double.parseDouble(txtPrecioM2.getText().trim()) <= 0){
            return "Ingrese el precio base por m2";
        }
        return null;
    }
    
    //Se crea el objeto de la subclase segun el tipo elegido
    UnidadInmobiliaria crearUnidad(){
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String proyecto = proyectoSeleccionado();
        String torre = cboTorre.getSelectedItem().toString();
        int piso = Integer.parseInt(txtPiso.getText().trim());
        double areaTechada = Double.parseDouble(txtAreaTechada.getText().trim());
        double areaLibre = Double.parseDouble(txtAreaLibre.getText().trim());
        int dormitorios = Integer.parseInt(txtDormitorios.getText().trim());
        String vista = cboVista.getSelectedItem().toString();
        double precioM2 = Double.parseDouble(txtPrecioM2.getText().trim());
        String tipo = cboTipo.getSelectedItem().toString();
        
        UnidadInmobiliaria unidad;
        if(tipo.equals("Flat")){
            unidad = new Flat(codigo, proyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2);
        }else if(tipo.equals("Duplex")){
            unidad = new Duplex(codigo, proyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2);
        }else{
            unidad = new Penthouse(codigo, proyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2);
        }
        return unidad;
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblProyecto = new JLabel("Proyecto");
        cboProyecto = new JComboBox<>();
        lblInfoProyecto = new JLabel(" ");
        lblCodigo = new JLabel("Codigo");
        lblTipo = new JLabel("Tipo");
        lblTorre = new JLabel("Torre");
        lblPiso = new JLabel("Piso");
        lblAreaTechada = new JLabel("Area techada m2");
        lblAreaLibre = new JLabel("Area libre m2");
        lblDormitorios = new JLabel("Dormitorios");
        lblVista = new JLabel("Vista");
        lblPrecioM2 = new JLabel("Precio por m2");
        txtCodigo = new JTextField();
        cboTipo = new JComboBox<>(new String[]{"Flat", "Duplex", "Penthouse"});
        cboTorre = new JComboBox<>();
        txtPiso = new JTextField();
        txtAreaTechada = new JTextField();
        txtAreaLibre = new JTextField("0");
        txtDormitorios = new JTextField();
        cboVista = new JComboBox<>(new String[]{"Exterior", "Interior"});
        txtPrecioM2 = new JTextField();
        btnBuscar = new JButton("Buscar");
        btnRegistrar = new JButton("Registrar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");
        tbUnidad = new JTable();
        jScrollPane1 = new JScrollPane(tbUnidad);

        setTitle(".: Gestion de Unidades Inmobiliarias :.");
        getContentPane().setLayout(null);
        
        agregar(lblProyecto, 30, 20, 110, 25);
        agregar(cboProyecto, 150, 20, 100, 25);
        agregar(lblInfoProyecto, 270, 20, 400, 25);
        agregar(lblCodigo, 30, 60, 110, 25);
        agregar(txtCodigo, 150, 60, 100, 25);
        agregar(btnBuscar, 260, 60, 90, 25);
        agregar(lblTipo, 30, 95, 110, 25);
        agregar(cboTipo, 150, 95, 120, 25);
        agregar(lblTorre, 30, 130, 110, 25);
        agregar(cboTorre, 150, 130, 60, 25);
        agregar(lblPiso, 30, 165, 110, 25);
        agregar(txtPiso, 150, 165, 60, 25);
        agregar(lblAreaTechada, 380, 60, 120, 25);
        agregar(txtAreaTechada, 510, 60, 90, 25);
        agregar(lblAreaLibre, 380, 95, 120, 25);
        agregar(txtAreaLibre, 510, 95, 90, 25);
        agregar(lblDormitorios, 380, 130, 120, 25);
        agregar(txtDormitorios, 510, 130, 90, 25);
        agregar(lblVista, 640, 60, 100, 25);
        agregar(cboVista, 740, 60, 110, 25);
        agregar(lblPrecioM2, 640, 95, 100, 25);
        agregar(txtPrecioM2, 740, 95, 110, 25);
        agregar(btnRegistrar, 220, 210, 110, 30);
        agregar(btnActualizar, 340, 210, 110, 30);
        agregar(btnEliminar, 460, 210, 110, 30);
        agregar(btnLimpiar, 580, 210, 110, 30);
        btnBuscar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        btnRegistrar.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        btnActualizar.setIcon(utilitario.Tema.icono("btn_editar.png"));
        btnEliminar.setIcon(utilitario.Tema.icono("btn_eliminar.png"));
        btnLimpiar.setIcon(utilitario.Tema.icono("btn_limpiar.png"));
        agregar(jScrollPane1, 30, 255, 900, 250);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarProyecto();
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
        tbUnidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                navegar();
            }
        });

        setSize(970, 560);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        if(Sistema.gestionUnidad.buscar(proyectoSeleccionado(), txtCodigo.getText().trim()) != null){
            JOptionPane.showMessageDialog(this, "Ya existe la unidad " + txtCodigo.getText().trim()
                    + " en el proyecto " + proyectoSeleccionado());
            return;
        }
        UnidadInmobiliaria unidad = crearUnidad();
        if(Sistema.gestionUnidad.registrar(unidad)){
            listarUnidades();
            limpiar();
            JOptionPane.showMessageDialog(this, "Unidad registrada. Precio calculado: "
                    + Validacion.moneda(unidad.calcularPrecio()));
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar la unidad");
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String error = validarFormulario();
        if(error != null){
            JOptionPane.showMessageDialog(this, error);
            return;
        }
        if(Sistema.gestionUnidad.actualizar(crearUnidad())){
            listarUnidades();
            JOptionPane.showMessageDialog(this, "Unidad actualizada con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo actualizar: la unidad no existe o ya fue separada/vendida");
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtCodigo.getText().trim();
        int respuesta = JOptionPane.showConfirmDialog(this, "Desea eliminar la unidad " + codigo + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if(respuesta != JOptionPane.YES_OPTION){
            return;
        }
        if(Sistema.gestionUnidad.eliminar(proyectoSeleccionado(), codigo)){
            listarUnidades();
            limpiar();
            JOptionPane.showMessageDialog(this, "Unidad eliminada con exito");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo eliminar: la unidad no existe o ya fue separada/vendida");
        }
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        UnidadInmobiliaria unidad = Sistema.gestionUnidad.buscar(proyectoSeleccionado(), txtCodigo.getText().trim());
        if(unidad != null){
            mostrar(unidad);
        }else{
            limpiar();
            JOptionPane.showMessageDialog(this, "No se encontro la unidad en el proyecto " + proyectoSeleccionado());
        }
    }
    
    void mostrar(UnidadInmobiliaria unidad){
        txtCodigo.setText(unidad.getCodigo());
        cboTipo.setSelectedItem(unidad.getTipo());
        cboTorre.setSelectedItem(unidad.getTorre());
        txtPiso.setText("" + unidad.getPiso());
        txtAreaTechada.setText("" + unidad.getAreaTechada());
        txtAreaLibre.setText("" + unidad.getAreaLibre());
        txtDormitorios.setText("" + unidad.getDormitorios());
        cboVista.setSelectedItem(unidad.getVista());
        txtPrecioM2.setText("" + unidad.getPrecioM2());
        txtCodigo.setEditable(false);
    }
    
    void navegar(){
        int fila = tbUnidad.getSelectedRow();
        if(fila >= 0){
            mostrar(Sistema.gestionUnidad.buscar(proyectoSeleccionado(), "" + tbUnidad.getValueAt(fila, 0)));
        }
    }

    // Variables declaration
    private JButton btnActualizar;
    private JButton btnBuscar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JButton btnRegistrar;
    private JComboBox<String> cboProyecto;
    private JComboBox<String> cboTipo;
    private JComboBox<String> cboTorre;
    private JComboBox<String> cboVista;
    private JScrollPane jScrollPane1;
    private JLabel lblAreaLibre;
    private JLabel lblAreaTechada;
    private JLabel lblCodigo;
    private JLabel lblDormitorios;
    private JLabel lblInfoProyecto;
    private JLabel lblPiso;
    private JLabel lblPrecioM2;
    private JLabel lblProyecto;
    private JLabel lblTipo;
    private JLabel lblTorre;
    private JLabel lblVista;
    private JTable tbUnidad;
    private JTextField txtAreaLibre;
    private JTextField txtAreaTechada;
    private JTextField txtCodigo;
    private JTextField txtDormitorios;
    private JTextField txtPiso;
    private JTextField txtPrecioM2;
    // End of variables declaration
}
