package com.fatec.myprojects; // Ajuste o nome do pacote conforme seu projeto

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class RaizesQuadraticActivity extends AppCompatActivity {

    private EditText etA, etB, etC;
    private TextView tvDelta, tvX1, tvX2, tvMensagemErro;

    /**
     * Classe de Controle para a lógica da Equação do 2º Grau.
     */
    public static class QuadraticController {
        private final double a, b, c;

        public QuadraticController(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public double calcularDelta() {
            // Delta = b^2 - 4ac
            return b * b - 4 * a * c;
        }

        public double[] calcularRaizes() {
            if (a == 0) {
                // Não é equação do 2o. grau
                return new double[] {Double.NaN, Double.NaN};
            }

            double delta = calcularDelta();

            if (delta < 0) {
                // Não possui raízes reais
                return new double[] {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
            }

            // Raízes x1 e x2: (-b +/- sqrt(delta)) / 2a
            double sqrtDelta = Math.sqrt(delta);
            double x1 = (-b + sqrtDelta) / (2 * a);
            double x2 = (-b - sqrtDelta) / (2 * a);

            return new double[] {x1, x2};
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quadratic);

        // Inicialização dos componentes
        etA = findViewById(R.id.etA);
        etB = findViewById(R.id.etB);
        etC = findViewById(R.id.etC);
        tvDelta = findViewById(R.id.tvDelta);
        tvX1 = findViewById(R.id.tvX1);
        tvX2 = findViewById(R.id.tvX2);
        tvMensagemErro = findViewById(R.id.tvMensagemErro);
        Button btnCalcular = findViewById(R.id.btnCalcularQuadratic);

        btnCalcular.setOnClickListener(v -> calcularEquacao());
    }

    private void calcularEquacao() {
        tvMensagemErro.setText(""); // Limpa mensagem de erro anterior

        try {
            // 1. Obter e validar entradas
            String strA = etA.getText().toString().trim();
            String strB = etB.getText().toString().trim();
            String strC = etC.getText().toString().trim();

            if (strA.isEmpty() || strB.isEmpty() || strC.isEmpty()) {
                tvMensagemErro.setText(getString(R.string.campo_obrigatorio));
                return;
            }

            double a = Double.parseDouble(strA);
            double b = Double.parseDouble(strB);
            double c = Double.parseDouble(strC);

            // 2. Instanciar a classe de controle
            QuadraticController controller = new QuadraticController(a, b, c);

            // 3. Calcular Delta
            double delta = controller.calcularDelta();
            // Usando Locale.getDefault() para formatação de ponto/vírgula conforme a localização
            tvDelta.setText(getString(R.string.delta_label) + String.format(Locale.getDefault(), " %.2f", delta));
            tvX1.setText(getString(R.string.x1_label));
            tvX2.setText(getString(R.string.x2_label));

            // 4. Verificar casos especiais (a=0 ou delta < 0)
            if (a == 0) {
                tvMensagemErro.setText(R.string.msg_nao_e_segundo_grau);
                return;
            }

            if (delta < 0) {
                tvMensagemErro.setText(R.string.msg_nao_tem_raizes_reais);
                return;
            }

            // 5. Calcular Raízes
            double[] raizes = controller.calcularRaizes();
            double x1 = raizes[0];
            double x2 = raizes[1];

            // 6. Exibir resultados das raízes
            tvX1.setText(getString(R.string.x1_label) + String.format(Locale.getDefault(), " %.2f", x1));
            tvX2.setText(getString(R.string.x2_label) + String.format(Locale.getDefault(), " %.2f", x2));

        } catch (NumberFormatException e) {
            tvMensagemErro.setText(R.string.erro_entrada_invalida);
        } catch (Exception e) {
            tvMensagemErro.setText(getString(R.string.erro_entrada_invalida) + " " + e.getMessage());
        }
    }
}