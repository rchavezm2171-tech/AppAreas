package com.unc.appareas.model;

/**
 * Clase base de Programación Orientada a Objetos (POO) que representa
 * una figura geométrica genérica con atributos Altura y Ancho.
 */
public class FiguraG {
    protected double Altura;
    protected double Ancho;

    public FiguraG() {
        this.Ancho = 0.0;
        this.Altura = 0.0;
    }

    public FiguraG(double ancho, double altura) {
        this.Ancho = ancho;
        this.Altura = altura;
    }

    public double getAltura() {
        return Altura;
    }

    public void setAltura(double altura) {
        this.Altura = altura;
    }

    public double getAncho() {
        return Ancho;
    }

    public void setAncho(double ancho) {
        this.Ancho = ancho;
    }

    public String getNombreFigura() {
        return "FiguraG";
    }

    /**
     * Calcula el área de la figura geométrica.
     * Las subclases sobrescriben este método aplicando polimorfismo.
     *
     * @return Área calculada de la figura.
     */
    public double CalcularArea() {
        return 0.0;
    }
}
