package com.unc.appareas.model;

/**
 * Subclase Rectangulo que hereda de FiguraG.
 * Fórmula: Ancho * Altura.
 */
public class Rectangulo extends FiguraG {

    public Rectangulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public String getNombreFigura() {
        return "Rectángulo";
    }

    @Override
    public double CalcularArea() {
        if (Ancho <= 0 || Altura <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        return Ancho * Altura;
    }
}
