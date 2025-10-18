/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rectangulos;

/**
 *
 * @author Juan David
 */
import Modelo.Punto;
import Modelo.ControRectangulo;
import Modelo.ModeloRectangulo;
import Modelo.VistaRectangulo;
import Modelo.Rectangulo;
        
public class Rectangulos {

    public static void main(String[] args) {
        Punto p1 = new Punto(0, 0);
        Punto p2 = new Punto(5, 10);
        Rectangulo rect = new Rectangulo(p1, p2);

        ModeloRectangulo model = new ModeloRectangulo(rect);
        VistaRectangulo view = new VistaRectangulo();
        ControRectangulo controller = new ControRectangulo(model, view);

        view.mostrarRectangulo(rect);
        controller.moverRectangulo(true); // Movimiento horizontal
        controller.escalarRectangulo();
    }
        
}
