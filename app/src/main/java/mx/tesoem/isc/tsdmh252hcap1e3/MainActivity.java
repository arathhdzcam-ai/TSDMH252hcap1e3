package mx.tesoem.isc.tsdmh252hcap1e3;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText mostrar, mostrar2;
    Button btnsumar, btnresta, btnmul, btndividir, btncubo, btnelevar, btnpotencia;
    TextView resultado;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mostrar = findViewById(R.id.mostrar);
        mostrar2 = findViewById(R.id.mostrar2);
        btnsumar = findViewById(R.id.btnsumar);
        btnresta = findViewById(R.id.btnresta);
        btnmul = findViewById(R.id.btnmul);
        btndividir = findViewById(R.id.btndividir);
        btncubo = findViewById(R.id.btncubo);
        btnpotencia = findViewById(R.id.btnpotencia);
        btnelevar = findViewById(R.id.btnelevar);
        resultado = findViewById(R.id.resultado);
    }


    public void OnClicksumar(View v) {
        int num1 = Integer.parseInt(mostrar.getText().toString());
        int num2 = Integer.parseInt(mostrar2.getText().toString());
        String cadena = "resultado= " + (num1 + num2);
        resultado.setText(cadena);
    }

    public void OnClickresta(View v) {
        int num1 = Integer.parseInt(mostrar.getText().toString());
        int num2 = Integer.parseInt(mostrar2.getText().toString());
        String cadena = "resultado= " + (num1 - num2);
        resultado.setText(cadena);
    }

    public void OnClickmul(View v) {
        int num1 = Integer.parseInt(mostrar.getText().toString());
        int num2 = Integer.parseInt(mostrar2.getText().toString());
        String cadena = "resultado= " + (num1 * num2);
        resultado.setText(cadena);
    }

    public void OnClickdividir(View v) {
        int num1 = Integer.parseInt(mostrar.getText().toString());
        int num2 = Integer.parseInt(mostrar2.getText().toString());
        String cadena = "resultado= " + (num1 / num2);
        resultado.setText(cadena);
    }

    public void OnClickelevar(View v) {
        try {
            double num = Double.parseDouble(mostrar.getText().toString());
            if (num >= 0) {
                double raiz = Math.sqrt(num);
                String cadena = "Raíz = " + raiz;
                resultado.setText(cadena);
            } else {
                resultado.setText("No se puede calcular la raíz de un número negativo");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida");
        }


    }

    public void OnClickcubo(View v) {
        try {
            String nStr = mostrar.getText().toString().trim(); // n viene de mostrar2

            if (!nStr.isEmpty()) {
                double n = Double.parseDouble(nStr);
                double cuadrado = n * n; // También puedes usar Math.pow(n, 2)
                resultado.setText("n² = " + cuadrado);
            } else {
                resultado.setText("Ingresa un número para n");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida. Usa solo números.");
        }
    }


    public void OnClickpotencia(View v) {
        try {
            String baseStr = mostrar.getText().toString();
            String expStr = mostrar2.getText().toString();

            if (!baseStr.isEmpty() && !expStr.isEmpty()) {
                double base = Double.parseDouble(baseStr);
                double exponente = Double.parseDouble(expStr);
                double resultadoPotencia = Math.pow(base, exponente);

                resultado.setText("Potencia = " + resultadoPotencia);
            } else {
                resultado.setText("Por favor ingresa ambos números");
            }
        } catch (NumberFormatException e) {
            resultado.setText("Entrada inválida. Usa solo números.");
        }
    }

}




