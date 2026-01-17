package com.rotadopescado.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnProdutos, btnSobre, btnContato;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnProdutos = findViewById(R.id.btnProdutos);
        btnSobre = findViewById(R.id.btnSobre);
        btnContato = findViewById(R.id.btnContato);

        btnProdutos.setOnClickListener(v ->
                Toast.makeText(this, "Tela de Produtos", Toast.LENGTH_SHORT).show()
        );

        btnSobre.setOnClickListener(v ->
                Toast.makeText(this, "Sobre a Empresa", Toast.LENGTH_SHORT).show()
        );

        btnContato.setOnClickListener(v ->
                Toast.makeText(this, "Contato", Toast.LENGTH_SHORT).show()
        );
    }
}
