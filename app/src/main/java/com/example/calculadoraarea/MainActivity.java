package com.example.calculadoraarea;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etBase, etAltura, etRadio;
    private TextView tvResultadoTriangulo, tvResultadoCircunferencia;
    private Button btnCalcularTriangulo, btnCalcularCircunferencia, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarElementos();
        configurarBotones();
    }

    private void inicializarElementos() {
        etBase = findViewById(R.id.etBase);
        etAltura = findViewById(R.id.etAltura);
        etRadio = findViewById(R.id.etRadio);
        tvResultadoTriangulo = findViewById(R.id.tvResultadoTriangulo);
        tvResultadoCircunferencia = findViewById(R.id.tvResultadoCircunferencia);
        btnCalcularTriangulo = findViewById(R.id.btnCalcularTriangulo);
        btnCalcularCircunferencia = findViewById(R.id.btnCalcularCircunferencia);
        btnSalir = findViewById(R.id.btnSalir);
    }

    private void configurarBotones() {
        btnCalcularTriangulo.setOnClickListener(v -> calcularAreaTriangulo());
        btnCalcularCircunferencia.setOnClickListener(v -> calcularAreaCircunferencia());
        btnSalir.setOnClickListener(v -> finish());
    }

    private void calcularAreaTriangulo() {
        String baseStr = etBase.getText().toString();
        String alturaStr = etAltura.getText().toString();

        if (baseStr.isEmpty() || alturaStr.isEmpty()) {
            tvResultadoTriangulo.setText("Por favor, ingresa todos los valores");
            return;
        }

        try {
            double base = Double.parseDouble(baseStr);
            double altura = Double.parseDouble(alturaStr);

            if (base <= 0 || altura <= 0) {
                tvResultadoTriangulo.setText("Los valores deben ser mayores a 0");
                return;
            }

            double area = (base * altura) / 2;
            tvResultadoTriangulo.setText("Área del triángulo: " + String.format("%.2f", area) + " unidades");

        } catch (NumberFormatException e) {
            tvResultadoTriangulo.setText("Error: Ingresa valores numéricos válidos");
        }
    }

    private void calcularAreaCircunferencia() {
        String radioStr = etRadio.getText().toString();

        if (radioStr.isEmpty()) {
            tvResultadoCircunferencia.setText("Por favor, ingresa el radio");
            return;
        }

        try {
            double radio = Double.parseDouble(radioStr);

            if (radio <= 0) {
                tvResultadoCircunferencia.setText("El radio debe ser mayor a 0");
                return;
            }

            double area = Math.PI * radio * radio;
            tvResultadoCircunferencia.setText("Área de la circunferencia: " + String.format("%.2f", area) + " unidades");

        } catch (NumberFormatException e) {
            tvResultadoCircunferencia.setText("Error: Ingresa un valor numérico válido");
        }
    }
}