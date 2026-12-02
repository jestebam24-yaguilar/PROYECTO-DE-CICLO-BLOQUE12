/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.IngenieroResidente;
import clases.Partida;
import clases.Proyecto;
import java.time.LocalDate;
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
public class frmAvanceObra extends javax.swing.JFrame{
    private DefaultTableModel modelo;

    public frmAvanceObra() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Torre");
        modelo.addColumn("Partida");
        modelo.addColumn("Peso %");
        modelo.addColumn("Avance %");
        modelo.addColumn("Aporte a la torre %");
        modelo.addColumn("Registrado por (DNI)");
        modelo.addColumn("Fecha");
        tbPartida.setModel(modelo);
        txtFecha.setText(LocalDate.now().toString());
        
        cargarProyectos();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    void cargarProyectos(){
        cboProyecto.removeAllItems();
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            cboProyecto.addItem(Sistema.gestionProyecto.obtenerProyectos()[i].getCodigo());
        }
        //El ingeniero residente solo registra avance de su proyecto
        if(Sistema.empleadoActual instanceof IngenieroResidente){
            IngenieroResidente ingeniero = (IngenieroResidente) Sistema.empleadoActual;
            cboProyecto.setSelectedItem(ingeniero.getCodigoProyecto());
            cboProyecto.setEnabled(false);
        }
    }
    
    Proyecto proyectoSeleccionado(){
        if(cboProyecto.getSelectedItem() == null){
            return null;
        }
        return Sistema.gestionProyecto.buscarPorCodigo(cboProyecto.getSelectedItem().toString());
    }
    
    void cambiarProyecto(){
        cboTorre.removeAllItems();
        Proyecto proyecto = proyectoSeleccionado();
        if(proyecto != null){
            for (int i = 0; i < proyecto.getCantidadTorres(); i++) {
                cboTorre.addItem(proyecto.nombreTorre(i));
            }
        }
        listarPartidas();
    }
    
    void listarPartidas(){
        modelo.setNumRows(0);
        Proyecto proyecto = proyectoSeleccionado();
        if(proyecto == null){
            return;
        }
        for (int i = 0; i < proyecto.obtenerTotalPartidas(); i++) {
            Partida partida = proyecto.obtenerPartidas()[i];
            String fecha = "";
            if(partida.getFechaRegistro() != null){
                fecha = partida.getFechaRegistro().toString();
            }
            Object[] fila = {partida.getTorre(), partida.getNombre(), partida.getPeso(), partida.getPorcentaje(),
                String.format("%.2f", partida.getPeso() * partida.getPorcentaje() / 100),
                partida.getDniIngeniero(), fecha};
            modelo.addRow(fila);
        }
        mostrarAvance();
    }
    
    void mostrarAvance(){
        Proyecto proyecto = proyectoSeleccionado();
        if(proyecto == null || cboTorre.getSelectedItem() == null){
            return;
        }
        String torre = cboTorre.getSelectedItem().toString();
        lblAvanceTorre.setText("Avance ponderado de la Torre " + torre + ": "
                + String.format("%.2f%%", proyecto.calcularAvanceTorre(torre)));
        lblAvanceProyecto.setText("Avance del proyecto " + proyecto.getNombre() + ": "
                + String.format("%.2f%%", proyecto.calcularAvanceProyecto()));
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblProyecto = new JLabel("Proyecto");
        cboProyecto = new JComboBox<>();
        lblTorre = new JLabel("Torre");
        cboTorre = new JComboBox<>();
        lblPartida = new JLabel("Partida");
        cboPartida = new JComboBox<>(new String[]{"Estructuras", "Albanileria", "Instalaciones", "Acabados"});
        lblPorcentaje = new JLabel("Avance %");
        txtPorcentaje = new JTextField();
        lblFecha = new JLabel("Fecha");
        txtFecha = new JTextField();
        btnRegistrar = new JButton("Registrar avance");
        btnRegistrar.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        lblAvanceTorre = new JLabel(" ");
        lblAvanceProyecto = new JLabel(" ");
        tbPartida = new JTable();
        jScrollPane1 = new JScrollPane(tbPartida);

        setTitle(".: Avance de Obra :.");
        getContentPane().setLayout(null);
        
        agregar(lblProyecto, 30, 20, 80, 25);
        agregar(cboProyecto, 110, 20, 100, 25);
        agregar(lblTorre, 240, 20, 50, 25);
        agregar(cboTorre, 290, 20, 60, 25);
        agregar(lblPartida, 30, 55, 80, 25);
        agregar(cboPartida, 110, 55, 140, 25);
        agregar(lblPorcentaje, 270, 55, 70, 25);
        agregar(txtPorcentaje, 340, 55, 60, 25);
        agregar(lblFecha, 420, 55, 50, 25);
        agregar(txtFecha, 470, 55, 100, 25);
        agregar(btnRegistrar, 590, 55, 150, 25);
        lblAvanceTorre.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        lblAvanceProyecto.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        agregar(lblAvanceTorre, 30, 95, 500, 25);
        agregar(lblAvanceProyecto, 30, 120, 600, 25);
        agregar(jScrollPane1, 30, 155, 740, 280);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarProyecto();
            }
        });
        cboTorre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarAvance();
            }
        });
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        setSize(810, 490);
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        Proyecto proyecto = proyectoSeleccionado();
        if(proyecto == null || cboTorre.getSelectedItem() == null){
            JOptionPane.showMessageDialog(this, "Seleccione proyecto y torre");
            return;
        }
        if(!Validacion.esDecimal(txtPorcentaje.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese el porcentaje de avance (0 a 100)");
            return;
        }
        if(!Validacion.esFecha(txtFecha.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese la fecha con formato aaaa-mm-dd");
            return;
        }
        double porcentaje = Double.parseDouble(txtPorcentaje.getText().trim());
        String torre = cboTorre.getSelectedItem().toString();
        String partida = cboPartida.getSelectedItem().toString();
        String dni = "";
        if(Sistema.empleadoActual != null){
            dni = Sistema.empleadoActual.getDni();
        }
        
        if(proyecto.registrarAvance(torre, partida, porcentaje, dni, Validacion.convertirFecha(txtFecha.getText()))){
            listarPartidas();
            txtPorcentaje.setText("");
            JOptionPane.showMessageDialog(this, "Avance registrado. Torre " + torre + ": "
                    + String.format("%.2f%%", proyecto.calcularAvanceTorre(torre)));
        }else{
            JOptionPane.showMessageDialog(this, "No se registro: el avance debe estar entre 0 y 100 "
                    + "y no puede ser menor al ya registrado ("
                    + proyecto.buscarPartida(torre, partida).getPorcentaje() + "%)");
        }
    }

    // Variables declaration
    private JButton btnRegistrar;
    private JComboBox<String> cboPartida;
    private JComboBox<String> cboProyecto;
    private JComboBox<String> cboTorre;
    private JScrollPane jScrollPane1;
    private JLabel lblAvanceProyecto;
    private JLabel lblAvanceTorre;
    private JLabel lblFecha;
    private JLabel lblPartida;
    private JLabel lblPorcentaje;
    private JLabel lblProyecto;
    private JLabel lblTorre;
    private JTable tbPartida;
    private JTextField txtFecha;
    private JTextField txtPorcentaje;
    // End of variables declaration 
}
