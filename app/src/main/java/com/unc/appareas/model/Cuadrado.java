package com.unc.appareas.model;

/**
 * Subclase Cuadrado que hereda de FiguraG.
 * Regla de negocio: solo existe área si Ancho == Altura (y ambos > 0).
 */
public class Cuadrado extends FiguraG {

    private static final double EPSILON = 1e-9;

    public Cuadrado(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public String getNombreFigura() {
        return "Cuadrado";
    }

    @Override
    public double CalcularArea() {
        if (Ancho <= 0 || Altura <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        if (Math.abs(Ancho - Altura) > EPSILON) {
            throw new IllegalArgumentException("Área no existe");
        }
        return Ancho * Altura;
    }
}
