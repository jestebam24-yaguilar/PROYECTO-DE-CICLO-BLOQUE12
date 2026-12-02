/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.ObservacionPostventa;
import clases.Proyecto;
import clases.Venta;
import java.time.LocalDate;
import javax.swing.JButton;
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
public class frmEntregaPostventa extends javax.swing.JFrame {
        private DefaultTableModel modelo;
    private Venta ventaActual;

    public frmEntregaPostventa() {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("N");
        modelo.addColumn("Contrato");
        modelo.addColumn("Unidad");
        modelo.addColumn("Descripcion");
        modelo.addColumn("Registro");
        modelo.addColumn("Estado");
        modelo.addColumn("Cierre");
        tbObservacion.setModel(modelo);
        txtFecha.setText(LocalDate.now().toString());
        
        listarObservaciones();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    double avanceDeLaTorre(Venta venta){
        Proyecto proyecto = Sistema.gestionProyecto.buscarPorCodigo(venta.getUnidad().getCodigoProyecto());
        if(proyecto == null){
            return 0;
        }
        return proyecto.calcularAvanceTorre(venta.getUnidad().getTorre());
    }
    
    void mostrarVenta(){
        if(ventaActual == null){
            lblDatos.setText(" ");
            lblEstado.setText(" ");
            return;
        }
        lblDatos.setText("Cliente: " + ventaActual.getCliente().getNombreCompleto() + "   |   Unidad: "
                + ventaActual.getUnidad().getCodigo() + " (" + ventaActual.getUnidad().getTipo() + ") Torre "
                + ventaActual.getUnidad().getTorre() + " - Proyecto " + ventaActual.getUnidad().getCodigoProyecto());
        lblEstado.setText("Estado: " + ventaActual.getEstado() + "   |   Avance de la torre: "
                + String.format("%.2f%%", avanceDeLaTorre(ventaActual)) + "   |   Saldo pendiente: "
                + Validacion.moneda(ventaActual.calcularSaldoPendiente()));
    }
    
    void listarObservaciones(){
        modelo.setNumRows(0);
        for (int i = 0; i < Sistema.gestionPostventa.obtenerTotalObservaciones(); i++) {
            ObservacionPostventa observacion = Sistema.gestionPostventa.obtenerObservaciones()[i];
            String estado = "Abierta";
            String cierre = "";
            if(observacion.isCerrada()){
                estado = "Cerrada";
                cierre = observacion.getFechaCierre().toString();
            }
            Object[] fila = {observacion.getNumero(), observacion.getNumeroContrato(), observacion.getCodigoUnidad(),
                observacion.getDescripcion(), observacion.getFechaRegistro(), estado, cierre};
            modelo.addRow(fila);
        }
    }
    
    String dniIngeniero(){
        if(Sistema.empleadoActual == null){
            return "";
        }
        return Sistema.empleadoActual.getDni();
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblContrato = new JLabel("N de contrato");
        txtContrato = new JTextField();
        btnBuscar = new JButton("Buscar");
        lblFecha = new JLabel("Fecha");
        txtFecha = new JTextField();
        lblDatos = new JLabel(" ");
        lblEstado = new JLabel(" ");
        btnEntregar = new JButton("Entregar unidad");
        jSeparator1 = new JSeparator();
        lblTituloPostventa = new JLabel("OBSERVACIONES DE POSTVENTA (GARANTIA)");
        lblDescripcion = new JLabel("Descripcion");
        txtDescripcion = new JTextField();
        btnRegistrarObservacion = new JButton("Registrar observacion");
        btnCerrarObservacion = new JButton("Cerrar observacion seleccionada");
        btnBuscar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        btnEntregar.setIcon(utilitario.Tema.icono("btn_firmar.png"));
        btnRegistrarObservacion.setIcon(utilitario.Tema.icono("btn_guardar.png"));
        btnCerrarObservacion.setIcon(utilitario.Tema.icono("btn_check.png"));
        tbObservacion = new JTable();
        jScrollPane1 = new JScrollPane(tbObservacion);

        setTitle(".: Entrega de Unidades y Postventa :.");
        getContentPane().setLayout(null);
        
        agregar(lblContrato, 30, 20, 100, 25);
        agregar(txtContrato, 130, 20, 90, 25);
        agregar(btnBuscar, 230, 20, 90, 25);
        agregar(lblFecha, 350, 20, 50, 25);
        agregar(txtFecha, 400, 20, 100, 25);
        agregar(lblDatos, 30, 55, 760, 25);
        lblEstado.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        agregar(lblEstado, 30, 80, 760, 25);
        agregar(btnEntregar, 30, 115, 160, 30);
        agregar(jSeparator1, 30, 158, 760, 5);
        lblTituloPostventa.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        agregar(lblTituloPostventa, 30, 165, 400, 25);
        agregar(lblDescripcion, 30, 200, 90, 25);
        agregar(txtDescripcion, 120, 200, 450, 25);
        agregar(btnRegistrarObservacion, 580, 200, 190, 25);
        agregar(jScrollPane1, 30, 235, 760, 200);
        agregar(btnCerrarObservacion, 30, 445, 250, 28);

        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        btnEntregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEntregarActionPerformed(evt);
            }
        });
        btnRegistrarObservacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarObservacionActionPerformed(evt);
            }
        });
        btnCerrarObservacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarObservacionActionPerformed(evt);
            }
        });

        setSize(830, 530);
    }

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        if(!Validacion.esEntero(txtContrato.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese el numero de contrato");
            return;
        }
        ventaActual = Sistema.gestionVenta.buscarPorContrato(Integer.parseInt(txtContrato.getText().trim()));
        mostrarVenta();
        if(ventaActual == null){
            JOptionPane.showMessageDialog(this, "No existe el contrato " + txtContrato.getText().trim());
        }
    }

    private void btnEntregarActionPerformed(java.awt.event.ActionEvent evt) {
        if(ventaActual == null){
            JOptionPane.showMessageDialog(this, "Primero busque el contrato");
            return;
        }
        if(!Validacion.esFecha(txtFecha.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese la fecha con formato aaaa-mm-dd");
            return;
        }
        //La venta valida el 100% de avance y que no haya saldo pendiente
        String error = Sistema.gestionVenta.entregarUnidad(ventaActual.getNumeroContrato(),
                avanceDeLaTorre(ventaActual), Validacion.convertirFecha(txtFecha.getText()));
        mostrarVenta();
        if(error == null){
            JOptionPane.showMessageDialog(this, "Unidad " + ventaActual.getUnidad().getCodigo() + " entregada con exito");
        }else{
            JOptionPane.showMessageDialog(this, error, "No se puede entregar", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void btnRegistrarObservacionActionPerformed(java.awt.event.ActionEvent evt) {
        if(ventaActual == null){
            JOptionPane.showMessageDialog(this, "Primero busque el contrato");
            return;
        }
        if(!ventaActual.getEstado().equals("Entregada")){
            JOptionPane.showMessageDialog(this, "Las observaciones de garantia se registran despues de la entrega");
            return;
        }
        if(Validacion.esVacio(txtDescripcion.getText())){
            JOptionPane.showMessageDialog(this, "Describa la observacion del cliente");
            return;
        }
        if(!Validacion.esFecha(txtFecha.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese la fecha con formato aaaa-mm-dd");
            return;
        }
        ObservacionPostventa observacion = Sistema.gestionPostventa.registrar(ventaActual.getNumeroContrato(),
                ventaActual.getUnidad().getCodigo(), txtDescripcion.getText().trim(),
                Validacion.convertirFecha(txtFecha.getText()), dniIngeniero());
        if(observacion != null){
            listarObservaciones();
            txtDescripcion.setText("");
            JOptionPane.showMessageDialog(this, "Observacion N " + observacion.getNumero() + " registrada");
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo registrar la observacion");
        }
    }

    private void btnCerrarObservacionActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tbObservacion.getSelectedRow();
        if(fila < 0){
            JOptionPane.showMessageDialog(this, "Seleccione una observacion de la tabla");
            return;
        }
        if(!Validacion.esFecha(txtFecha.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese la fecha con formato aaaa-mm-dd");
            return;
        }
        int numero = Integer.parseInt("" + tbObservacion.getValueAt(fila, 0));
        if(Sistema.gestionPostventa.cerrar(numero, Validacion.convertirFecha(txtFecha.getText()))){
            listarObservaciones();
            JOptionPane.showMessageDialog(this, "Observacion cerrada");
        }else{
            JOptionPane.showMessageDialog(this, "La observacion ya estaba cerrada");
        }
    }

    // Variables declaration
    private JButton btnBuscar;
    private JButton btnCerrarObservacion;
    private JButton btnEntregar;
    private JButton btnRegistrarObservacion;
    private JScrollPane jScrollPane1;
    private JSeparator jSeparator1;
    private JLabel lblContrato;
    private JLabel lblDatos;
    private JLabel lblDescripcion;
    private JLabel lblEstado;
    private JLabel lblFecha;
    private JLabel lblTituloPostventa;
    private JTable tbObservacion;
    private JTextField txtContrato;
    private JTextField txtDescripcion;
    private JTextField txtFecha;
    // End of variables declaration
}
