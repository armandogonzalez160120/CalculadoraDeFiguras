/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1calculadoradefiguras;

/**
 *
 * @author jorge
 */
public class TrianguloEquilatero implements FiguraGeometrica{
    private double lado;

    public TrianguloEquilatero(double lado) {
        this.lado = lado;
    }
    
    
    /**
     * @return the lado
     */
    public double getLado() {
        return lado;
    }

    /**
     * @param lado the lado to set
     */
    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return (Math.sqrt(3) / 4) * lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 3 * lado;
    }

    @Override
    public String getNombre() {
    return "triangulo equilatero";
    }

    
    
}
