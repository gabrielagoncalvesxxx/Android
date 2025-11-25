package com.fatec.myprojects; // Ajuste o nome do pacote conforme seu projeto

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class ComparaSomaActivity extends AppCompatActivity {

    private EditText etNum1, etNum2;
    private TextView tvMaior, tvSomatoria, tvMensagemErro;

    /**
     * Classe de Controle para a lógica de Comparação e Somatória.
     */
    public static class ComparaSomaController {

        public int encontrarMaior(int num1, int num2) {
            return Math.max(num1, num2);
        }

        public long somarImparesEntre(int num1, int num2) {
            long soma = 0;
            int menor = Math.min(num1, num2);
            int maior = Math.max(num1, num2);

            // A somatória é dos números ímpares *entre* os valores,
            // ou seja, o intervalo é exclusivo (menor + 1 até maior - 1)
            for (int i = menor + 1; i < maior; i++) {
                if (i % 2 != 0) { // Verifica se é ímpar
                    soma += i;
                }
            }
            return soma;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compara_soma);

        // Inicialização dos componentes
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvMaior = findViewById(R.id.tvMaior);
        tvSomatoria = findViewById(R.id.tvSomatoria);
        tvMensagemErro = findViewById(R.id.tvMensagemErroComparaSoma);
        Button btnMaior = findViewById(R.id.btnMaior);
        Button btnSomatoriaImpares = findViewById(R.id.btnSomatoriaImpares);

        btnMaior.setOnClickListener(v -> encontrarMaior());
        btnSomatoriaImpares.setOnClickListener(v -> calcularSomatoria());
    }

    private void encontrarMaior() {
        tvMensagemErro.setText("");
        tvSomatoria.setText(getString(R.string.somatoria_resultado_label) + " 0"); // Limpa o outro resultado

        try {
            int num1 = Integer.parseInt(etNum1.getText().toString().trim());
            int num2 = Integer.parseInt(etNum2.getText().toString().trim());

            ComparaSomaController controller = new ComparaSomaController();
            int maior = controller.encontrarMaior(num1, num2);

            tvMaior.setText(getString(R.string.maior_resultado_label) + " " + maior);

        } catch (NumberFormatException e) {
            tvMensagemErro.setText(R.string.erro_entrada_invalida);
        }
    }

    private void calcularSomatoria() {
        tvMensagemErro.setText("");
        tvMaior.setText(getString(R.string.maior_resultado_label)); // Limpa o outro resultado

        try {
            int num1 = Integer.parseInt(etNum1.getText().toString().trim());
            int num2 = Integer.parseInt(etNum2.getText().toString().trim());

            ComparaSomaController controller = new ComparaSomaController();
            long soma = controller.somarImparesEntre(num1, num2);

            tvSomatoria.setText(getString(R.string.somatoria_resultado_label) + " " + soma);

        } catch (NumberFormatException e) {
            tvMensagemErro.setText(R.string.erro_entrada_invalida);
        }
    }
}