package com.example.hamburgeriaz;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int quantidade = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Etapa 5 — somar quantidade
    public void somar(View view) {
        quantidade++;
        TextView textQuantidade = findViewById(R.id.textQuantidade);
        textQuantidade.setText(String.valueOf(quantidade));
    }

    // Etapa 5 — subtrair quantidade (sem negativos)
    public void subtrair(View view) {
        if (quantidade > 0) {
            quantidade--;
        }
        TextView textQuantidade = findViewById(R.id.textQuantidade);
        textQuantidade.setText(String.valueOf(quantidade));
    }

    // Etapa 6 — calcular preço total
    private int calcularTotal(boolean bacon, boolean queijo, boolean onionRings) {
        int preco = 20; // preço base
        if (bacon) preco += 2;
        if (queijo) preco += 2;
        if (onionRings) preco += 3;
        return preco * quantidade;
    }

    // Etapa 6 e 7 — enviar pedido
    public void enviarPedido(View view) {
        EditText editNome = findViewById(R.id.editNome);
        CheckBox checkBacon = findViewById(R.id.checkBacon);
        CheckBox checkQueijo = findViewById(R.id.checkQueijo);
        CheckBox checkOnionRings = findViewById(R.id.checkOnionRings);
        TextView textResumo = findViewById(R.id.textResumo);

        String nome = editNome.getText().toString();
        boolean temBacon = checkBacon.isChecked();
        boolean temQueijo = checkQueijo.isChecked();
        boolean temOnionRings = checkOnionRings.isChecked();
        int total = calcularTotal(temBacon, temQueijo, temOnionRings);

        // Monta o resumo
        String resumo = "Nome: " + nome + "\n" +
                "Tem Bacon? " + (temBacon ? "Sim" : "Não") + "\n" +
                "Tem Queijo? " + (temQueijo ? "Sim" : "Não") + "\n" +
                "Tem Onion Rings? " + (temOnionRings ? "Sim" : "Não") + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Preço final: R$ " + total;

        // Exibe na tela
        textResumo.setText(resumo);

        // Etapa 7 — Intent para envio por e-mail com action sendto
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:ernesto@hamburgeriaz.com.br"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, resumo);
        startActivity(intent);
    }
}
