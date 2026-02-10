/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1calculadoradefiguras;

import java.util.ArrayList;

/**
 *
 * @author jorge
 */
import java.util.ArrayList;

/**
 * Clase CalculadoraFiguras
 * 
 * Esta clase funciona como un administrador de figuras geométricas.
 * Permite almacenar diferentes tipos de figuras (círculos, rectángulos, etc.)
 * en una sola colección y luego imprimir sus datos.
 * 
 * Usa POLIMORFISMO porque todas las figuras se manejan como FiguraGeometrica,
 * pero cada una calcula su área y perímetro de forma diferente.
 */
public class CalculadoraFiguras {

    // Lista que almacenará todas las figuras geométricas agregadas
    private ArrayList<FiguraGeometrica> listaFiguras;

    /**
     * Constructor de la clase.
     * 
     * Se ejecuta cuando se crea un objeto CalculadoraFiguras.
     * Inicializa la lista vacía para poder guardar figuras.
     */
    public CalculadoraFiguras() {
        this.listaFiguras = new ArrayList<>();
    }
    
    /**
     * Método addFigura
     * 
     * Permite agregar cualquier figura geométrica a la lista.
     * 
     * @param figura Objeto de tipo FiguraGeometrica (puede ser círculo, cuadrado, etc.)
     */
    public void addFigura(FiguraGeometrica figura) {
        listaFiguras.add(figura);
    }

    /**
     * Método imprimirColeccionFiguras
     * 
     * Recorre toda la lista de figuras y muestra:
     * - Nombre de la figura
     * - Área calculada
     * - Perímetro calculado
     * 
     * Aquí ocurre el POLIMORFISMO:
     * Java automáticamente ejecuta el método correcto dependiendo del tipo real
     * de figura (círculo, triángulo, rectángulo, etc.)
     */
    public void imprimirColeccionFiguras() {

        // Título de la colección
        System.out.println("===== COLECCION DE FIGURAS =====");

        // Recorremos todas las figuras guardadas en la lista
        for (FiguraGeometrica figura : listaFiguras) {

            // Imprimimos el nombre de la figura
            System.out.println("Figura: " + figura.getNombre());

            // Imprimimos el área (se llama el método correcto según el tipo de figura)
            System.out.println("Area: " + figura.calcularArea());

            // Imprimimos el perímetro (también depende del tipo de figura)
            System.out.println("Perimetro: " + figura.calcularPerimetro());

            // Separador visual
            System.out.println("--------------------------------");
        }
    }
}

