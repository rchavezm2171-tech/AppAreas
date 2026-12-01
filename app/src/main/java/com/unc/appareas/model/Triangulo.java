package com.unc.appareas.model;

/**
 * Subclase Triangulo que hereda de FiguraG.
 * Fórmula: (Ancho * Altura) / 2.0.
 */
public class Triangulo extends FiguraG {

    public Triangulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public String getNombreFigura() {
        return "Triángulo";
    }

    @Override
    public double CalcularArea() {
        if (Ancho <= 0 || Altura <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        return (Ancho * Altura) / 2.0;
    }
}
