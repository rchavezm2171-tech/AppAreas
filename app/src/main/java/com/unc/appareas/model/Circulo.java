package com.unc.appareas.model;

/**
 * Subclase Circulo que hereda de FiguraG.
 * Regla de negocio: solo existe área si Ancho == Altura (diámetro consistente).
 * Fórmula: Math.PI * (Ancho / 2.0)^2.
 */
public class Circulo extends FiguraG {

    private static final double EPSILON = 1e-9;

    public Circulo(double ancho, double altura) {
        super(ancho, altura);
    }

    @Override
    public String getNombreFigura() {
        return "Círculo";
    }

    @Override
    public double CalcularArea() {
        if (Ancho <= 0 || Altura <= 0) {
            throw new IllegalArgumentException("El ancho y el alto deben ser mayores que cero.");
        }
        if (Math.abs(Ancho - Altura) > EPSILON) {
            throw new IllegalArgumentException("Área no existe");
        }
        double radio = Ancho / 2.0;
        return Math.PI * radio * radio;
    }
}
