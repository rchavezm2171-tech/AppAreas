package com.unc.appareas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;

import com.unc.appareas.model.Circulo;
import com.unc.appareas.model.Cuadrado;
import com.unc.appareas.model.FiguraG;
import com.unc.appareas.model.Rectangulo;
import com.unc.appareas.model.TipoFigura;
import com.unc.appareas.model.Triangulo;
import com.unc.appareas.presenter.AreaContract;
import com.unc.appareas.presenter.AreaPresenter;

import org.junit.Before;
import org.junit.Test;

/**
 * Pruebas unitarias JUnit 4 para la jerarquía POO (FiguraG) y el presentador MVP (AreaPresenter).
 */
public class AppAreasUnitTest {

    private FakeView fakeView;
    private AreaPresenter presenter;

    private static class FakeView implements AreaContract.View {
        String ultimoResultado;
        String ultimoError;

        @Override
        public void mostrarResultado(String resultadoFormateado) {
            this.ultimoResultado = resultadoFormateado;
            this.ultimoError = null;
        }

        @Override
        public void mostrarError(String mensajeError) {
            this.ultimoError = mensajeError;
            this.ultimoResultado = null;
        }
    }

    @Before
    public void setUp() {
        fakeView = new FakeView();
        presenter = new AreaPresenter(fakeView);
    }

    @Test
    public void triangulo_10x5_retorna25() {
        FiguraG triangulo = new Triangulo(10.0, 5.0);
        assertEquals(25.0, triangulo.CalcularArea(), 0.0001);

        presenter.calcularArea(TipoFigura.TRIANGULO, "10.0", "5.0");
        assertEquals("25.0", fakeView.ultimoResultado);
        assertNull(fakeView.ultimoError);
    }

    @Test
    public void cuadrado_10x10_retorna100() {
        FiguraG cuadrado = new Cuadrado(10.0, 10.0);
        assertEquals(100.0, cuadrado.CalcularArea(), 0.0001);

        presenter.calcularArea(TipoFigura.CUADRADO, "10.0", "10.0");
        assertEquals("100.0", fakeView.ultimoResultado);
        assertNull(fakeView.ultimoError);
    }

    @Test
    public void cuadrado_10x5_lanzaAreaNoExiste() {
        FiguraG cuadrado = new Cuadrado(10.0, 5.0);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, cuadrado::CalcularArea);
        assertEquals("Área no existe", ex.getMessage());

        presenter.calcularArea(TipoFigura.CUADRADO, "10.0", "5.0");
        assertEquals("Área no existe", fakeView.ultimoError);
        assertNull(fakeView.ultimoResultado);
    }

    @Test
    public void rectangulo_10x5_retorna50() {
        FiguraG rectangulo = new Rectangulo(10.0, 5.0);
        assertEquals(50.0, rectangulo.CalcularArea(), 0.0001);

        presenter.calcularArea(TipoFigura.RECTANGULO, "10.0", "5.0");
        assertEquals("50.0", fakeView.ultimoResultado);
        assertNull(fakeView.ultimoError);
    }

    @Test
    public void circulo_10x10_retorna78Punto54() {
        FiguraG circulo = new Circulo(10.0, 10.0);
        assertEquals(78.5398, circulo.CalcularArea(), 0.001);

        presenter.calcularArea(TipoFigura.CIRCULO, "10.0", "10.0");
        assertEquals("78.54", fakeView.ultimoResultado);
        assertNull(fakeView.ultimoError);
    }

    @Test
    public void circulo_10x5_lanzaAreaNoExiste() {
        FiguraG circulo = new Circulo(10.0, 5.0);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, circulo::CalcularArea);
        assertEquals("Área no existe", ex.getMessage());

        presenter.calcularArea(TipoFigura.CIRCULO, "10.0", "5.0");
        assertEquals("Área no existe", fakeView.ultimoError);
        assertNull(fakeView.ultimoResultado);
    }

    @Test
    public void camposVacios_muestraErrorSinCerrar() {
        presenter.calcularArea(TipoFigura.RECTANGULO, "", "5.0");
        assertEquals("Ingrese valores para Ancho y Alto.", fakeView.ultimoError);
        assertNull(fakeView.ultimoResultado);
    }

    @Test
    public void valoresCeroONegativos_muestraErrorSinCerrar() {
        presenter.calcularArea(TipoFigura.TRIANGULO, "0", "5.0");
        assertEquals("El ancho y el alto deben ser mayores que cero.", fakeView.ultimoError);

        presenter.calcularArea(TipoFigura.TRIANGULO, "-4", "5.0");
        assertEquals("El ancho y el alto deben ser mayores que cero.", fakeView.ultimoError);
    }

    @Test
    public void valoresNoNumericos_muestraErrorSinCerrar() {
        presenter.calcularArea(TipoFigura.CUADRADO, "abc", "10");
        assertEquals("Ingrese valores numéricos válidos.", fakeView.ultimoError);
    }
}
