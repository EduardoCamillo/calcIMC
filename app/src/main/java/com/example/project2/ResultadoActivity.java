package com.example.project2;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ResultadoActivity extends AppCompatActivity {

    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        resultado = findViewById(R.id.resultado);

        double imc = getIntent().getDoubleExtra("imc", 0);

        String classificacao;

        if(imc < 18.5){
            classificacao = "Abaixo do peso";
        } else if(imc < 25){
            classificacao = "Peso normal";
        } else if(imc < 30){
            classificacao = "Sobrepeso";
        } else {
            classificacao = "Obesidade";
        }

        resultado.setText("IMC: " + String.format("%.2f", imc) + "\n" + classificacao);

    }
}