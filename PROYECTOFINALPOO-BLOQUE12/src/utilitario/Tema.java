package utilitario;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.UIManager;

public class Tema {
    //Colores de la constructora: si se cambian aqui, cambia todo el sistema
    public static final Color AZUL = new Color(31, 58, 95);
    public static final Color DORADO = new Color(212, 160, 23);
    public static final Color FONDO = new Color(241, 244, 248);

    public static void aplicar(){
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            UIManager.put("nimbusBase", AZUL);
            UIManager.put("nimbusBlueGrey", new Color(170, 185, 205));
            UIManager.put("control", FONDO);
            UIManager.put("nimbusSelectionBackground", DORADO);
            UIManager.put("nimbusFocus", DORADO);
            UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 13));
        } catch (Exception e) {
            //Si falla, se queda el estilo normal de Windows
        }
    }

    //Devuelve el icono de la carpeta imagenes, o null si no existe (el boton queda solo con texto)
    public static ImageIcon icono(String nombre){
        java.net.URL ruta = Tema.class.getResource("/imagenes/" + nombre);
        if(ruta == null){
            return null;
        }
        return new ImageIcon(ruta);
    }
}