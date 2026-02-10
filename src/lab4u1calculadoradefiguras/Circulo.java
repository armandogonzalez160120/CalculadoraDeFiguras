/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4u1calculadoradefiguras;

/**
 *
 * @author jorge
 */
public class Circulo implements FiguraGeometrica {

    // Atributo que almacena el radio del círculo
    private double radio;

    // Constructor que inicializa el radio al crear el objeto
    public Circulo(double radio) {
        this.radio = radio;
    }

    // ==========================
    // Getters y Setters
    // ==========================

    /**
     * Devuelve el valor actual del radio
     * @return the radio
     */
    public double getRadio() {
        return radio;
    }

    /**
     * Modifica el valor del radio
     * @param radio the radio to set
     */
    public void setRadio(double radio) {
        this.radio = radio;
    }

    // ==========================
    // Métodos obligatorios de la interfaz
    // ==========================

    /**
     * Calcula el área del círculo usando la fórmula:
     * Área = π * radio²
     */
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    /**
     * Calcula el perímetro del círculo usando la fórmula:
     * Perímetro = 2 * π * radio
     */
    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    /**
     * Devuelve el nombre de la figura
     */
    @Override
    public String getNombre() {
        return "Circulo";
    }

}

