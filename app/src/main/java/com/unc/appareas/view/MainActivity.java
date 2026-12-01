package com.unc.appareas.view;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.unc.appareas.BuildConfig;
import com.unc.appareas.R;
import com.unc.appareas.model.TipoFigura;
import com.unc.appareas.presenter.AreaContract;
import com.unc.appareas.presenter.AreaPresenter;

/**
 * Vista principal (única actividad LAUNCHER) del patrón MVP.
 * Gestiona la interacción del usuario y delega toda la lógica al AreaPresenter.
 */
public class MainActivity extends AppCompatActivity implements AreaContract.View {

    private static final String TAG = "AppAreas";

    private RadioGroup rgFiguras;
    private EditText etAncho;
    private EditText etAlto;
    private TextView tvResultado;
    private AreaContract.Presenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rgFiguras = findViewById(R.id.rgFiguras);
        etAncho = findViewById(R.id.etAncho);
        etAlto = findViewById(R.id.etAlto);
        tvResultado = findViewById(R.id.tvResultado);
        Button btnCalcular = findViewById(R.id.btnCalcular);

        presenter = new AreaPresenter(this);

        btnCalcular.setOnClickListener(v -> {
            TipoFigura tipo = obtenerFiguraSeleccionada();
            String anchoTexto = etAncho.getText() != null ? etAncho.getText().toString() : "";
            String altoTexto = etAlto.getText() != null ? etAlto.getText().toString() : "";
            if (BuildConfig.DEBUG) {
                Log.i(TAG, "Solicitud de cálculo -> figura=" + tipo
                        + ", ancho=" + anchoTexto + ", alto=" + altoTexto);
            }
            presenter.calcularArea(tipo, anchoTexto, altoTexto);
        });
    }

    private TipoFigura obtenerFiguraSeleccionada() {
        int checkedId = rgFiguras.getCheckedRadioButtonId();
        if (checkedId == R.id.rbCuadrado) {
            return TipoFigura.CUADRADO;
        } else if (checkedId == R.id.rbRectangulo) {
            return TipoFigura.RECTANGULO;
        } else if (checkedId == R.id.rbTriangulo) {
            return TipoFigura.TRIANGULO;
        } else if (checkedId == R.id.rbCirculo) {
            return TipoFigura.CIRCULO;
        }
        return null;
    }

    @Override
    public void mostrarResultado(String resultadoFormateado) {
        tvResultado.setTextColor(ContextCompat.getColor(this, R.color.result_success));
        tvResultado.setText(resultadoFormateado);
    }

    @Override
    public void mostrarError(String mensajeError) {
        tvResultado.setTextColor(ContextCompat.getColor(this, R.color.result_error));
        tvResultado.setText(mensajeError);
    }
}
