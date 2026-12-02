/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Proyecto;
import clases.Empleado;
import clases.IngenieroResidente;
import clases.Partida;
import clases.Venta;
import clases.Comprobante;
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
 * @author Lee
 */
public class frmReportes extends javax.swing.JFrame {
    private DefaultTableModel modelo;

    public frmReportes() {
        initComponents();
        modelo = new DefaultTableModel();
        tbReporte.setModel(modelo);
        txtFechaCorte.setText(LocalDate.now().toString());
        txtDesde.setText(LocalDate.now().withDayOfMonth(1).toString());
        txtHasta.setText(LocalDate.now().toString());
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    //Prepara la tabla con las columnas del reporte elegido
    void prepararTabla(String[] columnas){
        modelo = new DefaultTableModel();
        for (int i = 0; i < columnas.length; i++) {
            modelo.addColumn(columnas[i]);
        }
        tbReporte.setModel(modelo);
    }
    
    //---------------- Reporte 1: inventario ----------------
    void reporteInventario(){
        prepararTabla(new String[]{"Proyecto", "Torre", "Disponibles", "Separadas", "Vendidas",
            "Entregadas", "Total", "% Vendido"});
        int totalDisponibles = 0, totalSeparadas = 0, totalVendidas = 0, totalEntregadas = 0;
        
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            Proyecto proyecto = Sistema.gestionProyecto.obtenerProyectos()[i];
            for (int t = 0; t < proyecto.getCantidadTorres(); t++) {
                String torre = proyecto.nombreTorre(t);
                int disponibles = Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Disponible");
                int separadas = Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Separada");
                int vendidas = Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Vendida");
                int entregadas = Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Entregada");
                int total = disponibles + separadas + vendidas + entregadas;
                double porcentaje = 0;
                if(total > 0){
                    porcentaje = (vendidas + entregadas) * 100.0 / total;
                }
                Object[] fila = {proyecto.getCodigo() + " - " + proyecto.getNombre(), torre, disponibles,
                    separadas, vendidas, entregadas, total, String.format("%.2f%%", porcentaje)};
                modelo.addRow(fila);
                
                totalDisponibles += disponibles;
                totalSeparadas += separadas;
                totalVendidas += vendidas;
                totalEntregadas += entregadas;
            }
        }
        int totalGeneral = totalDisponibles + totalSeparadas + totalVendidas + totalEntregadas;
        double porcentajeGeneral = 0;
        if(totalGeneral > 0){
            porcentajeGeneral = (totalVendidas + totalEntregadas) * 100.0 / totalGeneral;
        }
        modelo.addRow(new Object[]{"TOTAL", "", totalDisponibles, totalSeparadas, totalVendidas,
            totalEntregadas, totalGeneral, String.format("%.2f%%", porcentajeGeneral)});
        lblTotal.setText("Unidades registradas: " + totalGeneral);
    }
    
    //Venta cerrada = ya firmo contrato (incluye las que estan en morosidad o entregadas)
    boolean esVentaCerrada(Venta venta){
        return venta.getEstado().equals("Contrato Firmado") || venta.getEstado().equals("En Morosidad")
                || venta.getEstado().equals("Entregada");
    }
    
    //---------------- Reporte 2: productividad de asesores ----------------
    void reporteProductividadAsesores(){
        prepararTabla(new String[]{"DNI", "Asesor", "Ventas cerradas", "Monto vendido"});
        int totalVentas = 0;
        double totalMonto = 0;
        
        for (int i = 0; i < Sistema.gestionEmpleado.obtenerTotalEmpleados(); i++) {
            Empleado empleado = Sistema.gestionEmpleado.obtenerEmpleados()[i];
            if(!empleado.getRol().equals("Asesor Inmobiliario")){
                continue;
            }
            int cantidad = 0;
            double monto = 0;
            for (int j = 0; j < Sistema.gestionVenta.obtenerTotalVentas(); j++) {
                Venta venta = Sistema.gestionVenta.obtenerVentas()[j];
                if(venta.getDniAsesor().equals(empleado.getDni()) && esVentaCerrada(venta)){
                    cantidad++;
                    monto = monto + venta.calcularPrecioTotal();
                }
            }
            modelo.addRow(new Object[]{empleado.getDni(), empleado.getNombreCompleto(), cantidad,
                Validacion.moneda(monto)});
            totalVentas += cantidad;
            totalMonto += monto;
        }
        modelo.addRow(new Object[]{"TOTAL", "", totalVentas, Validacion.moneda(totalMonto)});
        lblTotal.setText("Monto total vendido: " + Validacion.moneda(totalMonto));
    }
    
    //---------------- Reporte 3: avance registrado por ingeniero ----------------
    void reporteProductividadIngenieros(){
        prepararTabla(new String[]{"DNI", "Ingeniero", "CIP", "Proyecto", "Partidas registradas",
            "Avance del proyecto"});
        int totalPartidas = 0;
        
        for (int i = 0; i < Sistema.gestionEmpleado.obtenerTotalEmpleados(); i++) {
            Empleado empleado = Sistema.gestionEmpleado.obtenerEmpleados()[i];
            if(!(empleado instanceof IngenieroResidente)){
                continue;
            }
            IngenieroResidente ingeniero = (IngenieroResidente) empleado;
            Proyecto proyecto = Sistema.gestionProyecto.buscarPorCodigo(ingeniero.getCodigoProyecto());
            int registradas = 0;
            double avance = 0;
            String nombreProyecto = ingeniero.getCodigoProyecto();
            if(proyecto != null){
                nombreProyecto = proyecto.getCodigo() + " - " + proyecto.getNombre();
                avance = proyecto.calcularAvanceProyecto();
                for (int j = 0; j < proyecto.obtenerTotalPartidas(); j++) {
                    Partida partida = proyecto.obtenerPartidas()[j];
                    if(partida.getDniIngeniero().equals(ingeniero.getDni())){
                        registradas++;
                    }
                }
            }
            modelo.addRow(new Object[]{ingeniero.getDni(), ingeniero.getNombreCompleto(), ingeniero.getCip(),
                nombreProyecto, registradas, String.format("%.2f%%", avance)});
            totalPartidas += registradas;
        }
        modelo.addRow(new Object[]{"TOTAL", "", "", "", totalPartidas, ""});
        lblTotal.setText("Partidas con avance registrado: " + totalPartidas);
    }
    
    //---------------- Reporte 4: cartera morosa ----------------
    void reporteCarteraMorosa(){
        if(!Validacion.esFecha(txtFechaCorte.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese la fecha de corte con formato aaaa-mm-dd");
            return;
        }
        LocalDate corte = Validacion.convertirFecha(txtFechaCorte.getText());
        prepararTabla(new String[]{"Contrato", "DNI", "Cliente", "Unidad", "Cuotas vencidas",
            "Monto adeudado", "Intereses", "Dias de atraso"});
        double totalAdeudado = 0;
        double totalIntereses = 0;
        
        for (int i = 0; i < Sistema.gestionVenta.obtenerTotalVentas(); i++) {
            Venta venta = Sistema.gestionVenta.obtenerVentas()[i];
            if(!venta.esModificable() || venta.contarCuotasVencidas(corte) == 0){
                continue;
            }
            double adeudado = venta.calcularMontoVencido(corte);
            double intereses = venta.calcularInteresesPendientes(corte);
            modelo.addRow(new Object[]{venta.getNumeroContrato(), venta.getCliente().getDni(),
                venta.getCliente().getNombreCompleto(), venta.getUnidad().getCodigo(),
                venta.contarCuotasVencidas(corte), Validacion.moneda(adeudado), Validacion.moneda(intereses),
                venta.calcularDiasMaximoAtraso(corte)});
            totalAdeudado += adeudado;
            totalIntereses += intereses;
        }
        modelo.addRow(new Object[]{"TOTAL", "", "", "", "", Validacion.moneda(totalAdeudado),
            Validacion.moneda(totalIntereses), ""});
        lblTotal.setText("Deuda vencida total: " + Validacion.moneda(totalAdeudado + totalIntereses));
    }
    
    //---------------- Reporte 5: ingresos por rango de fechas ----------------
    void reporteIngresos(){
        if(!Validacion.esFecha(txtDesde.getText()) || !Validacion.esFecha(txtHasta.getText())){
            JOptionPane.showMessageDialog(this, "Ingrese las fechas con formato aaaa-mm-dd");
            return;
        }
        LocalDate desde = Validacion.convertirFecha(txtDesde.getText());
        LocalDate hasta = Validacion.convertirFecha(txtHasta.getText());
        if(desde.isAfter(hasta)){
            JOptionPane.showMessageDialog(this, "La fecha inicial no puede ser mayor que la final");
            return;
        }
        prepararTabla(new String[]{"Proyecto", "Unidades", "Adicionales", "Paquetes", "Intereses", "Total"});
        double totalUnidades = 0, totalAdicionales = 0, totalPaquetes = 0, totalIntereses = 0;
        
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            Proyecto proyecto = Sistema.gestionProyecto.obtenerProyectos()[i];
            double unidades = 0, adicionales = 0, paquetes = 0, intereses = 0;
            
            for (int j = 0; j < Sistema.gestionVenta.obtenerTotalComprobantes(); j++) {
                Comprobante comprobante = Sistema.gestionVenta.obtenerComprobantes()[j];
                Venta venta = comprobante.getVenta();
                if(!venta.getUnidad().getCodigoProyecto().equals(proyecto.getCodigo())){
                    continue;
                }
                if(comprobante.getFecha().isBefore(desde) || comprobante.getFecha().isAfter(hasta)){
                    continue;
                }
                //Cada pago se reparte segun lo que pesa cada concepto en el precio total
                double precioTotal = venta.calcularPrecioTotal();
                unidades += comprobante.getMonto() * venta.getPrecioUnidad() / precioTotal;
                adicionales += comprobante.getMonto() * venta.calcularPrecioAdicionales() / precioTotal;
                paquetes += comprobante.getMonto() * venta.calcularPrecioPaquetes() / precioTotal;
                intereses += comprobante.getInteres();
            }
            double total = unidades + adicionales + paquetes + intereses;
            modelo.addRow(new Object[]{proyecto.getCodigo() + " - " + proyecto.getNombre(),
                Validacion.moneda(unidades), Validacion.moneda(adicionales), Validacion.moneda(paquetes),
                Validacion.moneda(intereses), Validacion.moneda(total)});
            totalUnidades += unidades;
            totalAdicionales += adicionales;
            totalPaquetes += paquetes;
            totalIntereses += intereses;
        }
        double totalGeneral = totalUnidades + totalAdicionales + totalPaquetes + totalIntereses;
        modelo.addRow(new Object[]{"TOTAL", Validacion.moneda(totalUnidades), Validacion.moneda(totalAdicionales),
            Validacion.moneda(totalPaquetes), Validacion.moneda(totalIntereses), Validacion.moneda(totalGeneral)});
        lblTotal.setText("Ingresos del " + desde + " al " + hasta + ": " + Validacion.moneda(totalGeneral));
    }
    
    private void agregar(JComponent componente, int x, int y, int ancho, int alto){
        componente.setBounds(x, y, ancho, alto);
        getContentPane().add(componente);
    }

    private void initComponents() {
        lblReporte = new JLabel("Reporte");
        cboReporte = new JComboBox<>();
        cboReporte.addItem("Inventario por proyecto y torre");
        cboReporte.addItem("Productividad de asesores");
        cboReporte.addItem("Avance registrado por ingeniero");
        cboReporte.addItem("Cartera morosa");
        cboReporte.addItem("Ingresos por rango de fechas");
        btnGenerar = new JButton("Generar");
        lblFechaCorte = new JLabel("Fecha de corte");
        txtFechaCorte = new JTextField();
        lblDesde = new JLabel("Desde");
        txtDesde = new JTextField();
        lblHasta = new JLabel("Hasta");
        txtHasta = new JTextField();
        lblTotal = new JLabel(" ");
        tbReporte = new JTable();
        jScrollPane1 = new JScrollPane(tbReporte);

        setTitle(".: Reportes Gerenciales :.");
        getContentPane().setLayout(null);
        
        agregar(lblReporte, 30, 20, 80, 25);
        agregar(cboReporte, 110, 20, 260, 25);
        agregar(btnGenerar, 390, 20, 110, 25);
        btnGenerar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        
        agregar(lblFechaCorte, 30, 55, 100, 25);
        agregar(txtFechaCorte, 130, 55, 100, 25);
        agregar(lblDesde, 260, 55, 50, 25);
        agregar(txtDesde, 310, 55, 100, 25);
        agregar(lblHasta, 430, 55, 50, 25);
        agregar(txtHasta, 480, 55, 100, 25);
        agregar(jScrollPane1, 30, 95, 820, 330);
        lblTotal.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        agregar(lblTotal, 30, 435, 820, 25);

        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        setSize(890, 520);
    }

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {
        String reporte = cboReporte.getSelectedItem().toString();
        if(reporte.equals("Inventario por proyecto y torre")){
            reporteInventario();
        }
        if(reporte.equals("Productividad de asesores")){
            reporteProductividadAsesores();
        }
        if(reporte.equals("Avance registrado por ingeniero")){
            reporteProductividadIngenieros();
        }
        if(reporte.equals("Cartera morosa")){
            reporteCarteraMorosa();
        }
        if(reporte.equals("Ingresos por rango de fechas")){
            reporteIngresos();
        }
    }

    // Variables declaration
    private JButton btnGenerar;
    private JComboBox<String> cboReporte;
    private JScrollPane jScrollPane1;
    private JLabel lblReporte;
    private JLabel lblTotal;
    private JTable tbReporte;
    private JLabel lblFechaCorte;
    private JTextField txtFechaCorte;
    private JLabel lblDesde;
    private JLabel lblHasta;
    private JTextField txtDesde;
    private JTextField txtHasta;
    // End of variables declaration
}
