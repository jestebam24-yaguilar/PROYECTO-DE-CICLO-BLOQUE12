/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilitario;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JDesktopPane;

/**
 *
 * @author Lee
 */
public class EscritorioPersonalizado extends JDesktopPane {
    private BufferedImage img;

    public EscritorioPersonalizado() {
        try {
            img = ImageIO.read(getClass().getResourceAsStream("/imagenes/fondoConstructora.jpg"));
        } catch (Exception e) {
            //Si no esta la imagen, el escritorio queda con su color normal
            img = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(img != null){
            g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }
    }
    
}
