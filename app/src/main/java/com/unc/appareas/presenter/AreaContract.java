package com.unc.appareas.presenter;

import com.unc.appareas.model.TipoFigura;

/**
 * Contrato MVP que desacopla la Vista (MainActivity) del Presentador (AreaPresenter).
 */
public interface AreaContract {

    interface View {
        void mostrarResultado(String resultadoFormateado);
        void mostrarError(String mensajeError);
    }

    interface Presenter {
        void calcularArea(TipoFigura tipoFigura, String anchoTexto, String altoTexto);
    }
}
