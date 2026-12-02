/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import clases.Proyecto;
import clases.UnidadInmobiliaria;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import utilitario.Sistema;
import utilitario.Validacion;/**
 *
 * @author Antonio
 */
public class frmVistaTorre extends javax.swing.JFrame{
     //Un color por cada estado de la unidad
    private static final Color COLOR_DISPONIBLE = new Color(46, 204, 113);
    private static final Color COLOR_SEPARADA = new Color(241, 196, 15);
    private static final Color COLOR_VENDIDA = new Color(231, 76, 60);
    private static final Color COLOR_ENTREGADA = new Color(52, 152, 219);

    public frmVistaTorre() {
        initComponents();
        cargarProyectos();
        setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }
    
    void cargarProyectos(){
        cboProyecto.removeAllItems();
        for (int i = 0; i < Sistema.gestionProyecto.obtenerTotalProyectos(); i++) {
            cboProyecto.addItem(Sistema.gestionProyecto.obtenerProyectos()[i].getCodigo());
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
    }
    
    Color colorDelEstado(String estado){
        if(estado.equals("Disponible")){
            return COLOR_DISPONIBLE;
        }else if(estado.equals("Separada")){
            return COLOR_SEPARADA;
        }else if(estado.equals("Vendida")){
            return COLOR_VENDIDA;
        }
        return COLOR_ENTREGADA;
    }
    
    int contarUnidadesDelPiso(String codigoProyecto, String torre, int piso){
        int contador = 0;
        for (int i = 0; i < Sistema.gestionUnidad.obtenerTotalUnidades(); i++) {
            UnidadInmobiliaria unidad = Sistema.gestionUnidad.obtenerUnidades()[i];
            if(unidad.getCodigoProyecto().equals(codigoProyecto) && unidad.getTorre().equals(torre)
                    && unidad.getPiso() == piso){
                contador++;
            }
        }
        return contador;
    }
    
    //Dibuja la torre: una fila por piso (del ultimo al primero) y un cuadro por unidad
    void mostrarTorre(){
        Proyecto proyecto = proyectoSeleccionado();
        if(proyecto == null || cboTorre.getSelectedItem() == null){
            return;
        }
        String torre = cboTorre.getSelectedItem().toString();
        
        int maximoPorPiso = 1;
        for (int piso = 1; piso <= proyecto.getCantidadPisos(); piso++) {
            if(contarUnidadesDelPiso(proyecto.getCodigo(), torre, piso) > maximoPorPiso){
                maximoPorPiso = contarUnidadesDelPiso(proyecto.getCodigo(), torre, piso);
            }
        }
        
        pnlTorre.removeAll();
        pnlTorre.setLayout(new GridLayout(proyecto.getCantidadPisos(), maximoPorPiso + 1, 4, 4));
        for (int piso = proyecto.getCantidadPisos(); piso >= 1; piso--) {
            JLabel lblPiso = new JLabel("Piso " + piso, SwingConstants.CENTER);
            pnlTorre.add(lblPiso);
            int agregadas = 0;
            for (int i = 0; i < Sistema.gestionUnidad.obtenerTotalUnidades(); i++) {
                UnidadInmobiliaria unidad = Sistema.gestionUnidad.obtenerUnidades()[i];
                if(unidad.getCodigoProyecto().equals(proyecto.getCodigo()) && unidad.getTorre().equals(torre)
                        && unidad.getPiso() == piso){
                    JLabel celda = new JLabel(unidad.getCodigo() + " - " + unidad.getTipo(), SwingConstants.CENTER);
                    celda.setOpaque(true);
                    celda.setBackground(colorDelEstado(unidad.getEstado()));
                    celda.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                    celda.setToolTipText(unidad.getEstado() + " | " + unidad.getDormitorios() + " dorm. | "
                            + unidad.getAreaTechada() + " m2 | " + Validacion.moneda(unidad.calcularPrecio()));
                    pnlTorre.add(celda);
                    agregadas++;
                }
            }
            //Se completan los espacios vacios del piso
            for (int i = agregadas; i < maximoPorPiso; i++) {
                pnlTorre.add(new JLabel(""));
            }
        }
        pnlTorre.revalidate();
        pnlTorre.repaint();
        
        lblResumen.setText("Torre " + torre + "  -  Disponibles: "
                + Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Disponible")
                + "  |  Separadas: " + Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Separada")
                + "  |  Vendidas: " + Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Vendida")
                + "  |  Entregadas: " + Sistema.gestionUnidad.contarPorEstado(proyecto.getCodigo(), torre, "Entregada"));
    }
    
    JLabel crearLeyenda(String texto, Color color){
        JLabel leyenda = new JLabel(texto, SwingConstants.CENTER);
        leyenda.setOpaque(true);
        leyenda.setBackground(color);
        return leyenda;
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
        btnMostrar = new JButton("Mostrar");
        pnlTorre = new JPanel();
        jScrollPane1 = new JScrollPane(pnlTorre);
        lblResumen = new JLabel(" ");

        setTitle(".: Vista por Torre y Piso :.");
        getContentPane().setLayout(null);
        
        agregar(lblProyecto, 30, 20, 70, 25);
        agregar(cboProyecto, 100, 20, 100, 25);
        agregar(lblTorre, 220, 20, 50, 25);
        agregar(cboTorre, 270, 20, 60, 25);
        agregar(btnMostrar, 350, 20, 100, 25);
        btnMostrar.setIcon(utilitario.Tema.icono("btn_buscar.png"));
        agregar(crearLeyenda("Disponible", COLOR_DISPONIBLE), 480, 20, 85, 25);
        agregar(crearLeyenda("Separada", COLOR_SEPARADA), 570, 20, 85, 25);
        agregar(crearLeyenda("Vendida", COLOR_VENDIDA), 660, 20, 85, 25);
        agregar(crearLeyenda("Entregada", COLOR_ENTREGADA), 750, 20, 85, 25);
        agregar(jScrollPane1, 30, 60, 805, 400);
        lblResumen.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        agregar(lblResumen, 30, 470, 805, 25);

        cboProyecto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cambiarProyecto();
            }
        });
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mostrarTorre();
            }
        });

        setSize(880, 550);
    }

    // Variables declaration
    private JButton btnMostrar;
    private JComboBox<String> cboProyecto;
    private JComboBox<String> cboTorre;
    private JScrollPane jScrollPane1;
    private JLabel lblProyecto;
    private JLabel lblResumen;
    private JLabel lblTorre;
    private JPanel pnlTorre;
    // End of variables declaration 
}
