/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab4u1calculadoradefiguras;

/**
 *
 * @author jorge
 */
public class LAB4U1CalculadoraDeFiguras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Creamos un objeto de tipo CalculadoraFiguras
        // Este objeto será el encargado de almacenar y manejar todas las figuras
        CalculadoraFiguras calc = new CalculadoraFiguras();

        // ==========================
        // Creación de figuras geométricas
        // ==========================
        // Se crea un círculo con radio 5
        FiguraGeometrica circulo = new Circulo(5);

        // Se crea un rectángulo con base 5 y altura 20
        FiguraGeometrica rectangulo = new Rectangulo(5, 20);

        // Se crea un triángulo equilátero con lado 5
        FiguraGeometrica triangulo = new TrianguloEquilatero(5);

        // ==========================
        // Agregar figuras a la calculadora
        // ==========================
        // Se agregan las figuras creadas a la colección
        calc.addFigura(circulo);
        calc.addFigura(rectangulo);
        calc.addFigura(triangulo);

        // ==========================
        // Imprimir resultados
        // ==========================
        // Se imprime la información de todas las figuras:
        // nombre, área y perímetro
        calc.imprimirColeccionFiguras();

    }
}
