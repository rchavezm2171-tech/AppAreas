package com.unc.appareas.presenter;

import android.util.Log;

import com.unc.appareas.BuildConfig;
import com.unc.appareas.model.Circulo;
import com.unc.appareas.model.Cuadrado;
import com.unc.appareas.model.FiguraG;
import com.unc.appareas.model.Rectangulo;
import com.unc.appareas.model.TipoFigura;
import com.unc.appareas.model.Triangulo;

import java.util.Locale;

/**
 * Presentador MVP encargado de validar entradas, instanciar polimórficamente
 * las subclases de FiguraG, invocar CalcularArea() y devolver el resultado a la Vista.
 */
public class AreaPresenter implements AreaContract.Presenter {

    private static final String TAG = "AppAreas";
    private final AreaContract.View view;

    public AreaPresenter(AreaContract.View view) {
        this.view = view;
    }

    @Override
    public void calcularArea(TipoFigura tipoFigura, String anchoTexto, String altoTexto) {
        if (tipoFigura == null) {
            logWarn("No se seleccionó ninguna figura geométrica.");
            view.mostrarError("Seleccione una figura geométrica.");
            return;
        }

        if (anchoTexto == null || anchoTexto.trim().isEmpty()
                || altoTexto == null || altoTexto.trim().isEmpty()) {
            logWarn("Campos vacíos detectados: ancho='" + anchoTexto + "', alto='" + altoTexto + "'");
            view.mostrarError("Ingrese valores para Ancho y Alto.");
            return;
        }

        double ancho;
        double alto;
        try {
            ancho = Double.parseDouble(anchoTexto.trim().replace(',', '.'));
            alto = Double.parseDouble(altoTexto.trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            logWarn("Formato numérico inválido: ancho='" + anchoTexto + "', alto='" + altoTexto + "'");
            view.mostrarError("Ingrese valores numéricos válidos.");
            return;
        }

        if (Double.isNaN(ancho) || Double.isInfinite(ancho)
                || Double.isNaN(alto) || Double.isInfinite(alto)
                || ancho <= 0 || alto <= 0) {
            logWarn("Valores menores o iguales a cero: ancho=" + ancho + ", alto=" + alto);
            view.mostrarError("El ancho y el alto deben ser mayores que cero.");
            return;
        }

        FiguraG figura = crearFigura(tipoFigura, ancho, alto);
        try {
            double area = figura.CalcularArea();
            String areaFormateada = formatearArea(area);
            logDebug("Figura " + figura.getNombreFigura()
                    + ": ancho=" + ancho + ", alto=" + alto
                    + " -> Área = " + areaFormateada);
            view.mostrarResultado(areaFormateada);
        } catch (IllegalArgumentException ex) {
            logWarn("Figura " + figura.getNombreFigura()
                    + ": ancho=" + ancho + ", alto=" + alto
                    + " -> " + ex.getMessage());
            view.mostrarError(ex.getMessage());
        }
    }

    private FiguraG crearFigura(TipoFigura tipoFigura, double ancho, double alto) {
        switch (tipoFigura) {
            case CUADRADO:
                return new Cuadrado(ancho, alto);
            case RECTANGULO:
                return new Rectangulo(ancho, alto);
            case TRIANGULO:
                return new Triangulo(ancho, alto);
            case CIRCULO:
                return new Circulo(ancho, alto);
            default:
                throw new IllegalArgumentException("Figura no soportada.");
        }
    }

    public static String formatearArea(double area) {
        if (Math.abs(area - Math.rint(area)) < 1e-9) {
            return String.format(Locale.US, "%.1f", area);
        }
        return String.format(Locale.US, "%.2f", area);
    }

    private void logDebug(String mensaje) {
        if (BuildConfig.DEBUG) {
            try {
                Log.d(TAG, mensaje);
            } catch (RuntimeException ignored) {
                // Evita error en pruebas unitarias JVM cuando Log no está mockeado
            }
        }
    }

    private void logWarn(String mensaje) {
        if (BuildConfig.DEBUG) {
            try {
                Log.w(TAG, mensaje);
            } catch (RuntimeException ignored) {
                // Evita error en pruebas unitarias JVM cuando Log no está mockeado
            }
        }
    }
}
