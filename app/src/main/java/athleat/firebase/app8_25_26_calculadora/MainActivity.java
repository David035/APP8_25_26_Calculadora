package athleat.firebase.app8_25_26_calculadora;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = 0;
    private boolean isOperatorPressed = false;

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

        tvDisplay = findViewById(R.id.tvDisplay);

        // Botones números
        setupNumberButton(R.id.btn0, "0");
        setupNumberButton(R.id.btn1, "1");
        setupNumberButton(R.id.btn2, "2");
        setupNumberButton(R.id.btn3, "3");
        setupNumberButton(R.id.btn4, "4");
        setupNumberButton(R.id.btn5, "5");
        setupNumberButton(R.id.btn6, "6");
        setupNumberButton(R.id.btn7, "7");
        setupNumberButton(R.id.btn8, "8");
        setupNumberButton(R.id.btn9, "9");
        setupNumberButton(R.id.btnPoint, ".");

        // Botones operadores
        setupOperatorButton(R.id.btnPlus, "+");
        setupOperatorButton(R.id.btnMinus, "-");
        setupOperatorButton(R.id.btnMultiply, "*");
        setupOperatorButton(R.id.btnDivide, "/");

        // Botón restaurar
        Button btnRestore = findViewById(R.id.btnRestore);
        btnRestore.setOnClickListener(v -> restoreValues());
    }

    private void setupNumberButton(int buttonId, String value) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> inputNumber(value));
    }

    private void setupOperatorButton(int buttonId, String op) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> selectOperator(op));
    }

    private void inputNumber(String num) {
        if (num.equals(".")) {
            // Evitar múltiples puntos decimales
            if (!currentInput.contains(".")) {
                if (currentInput.isEmpty()) {
                    currentInput = "0.";
                } else {
                    currentInput += ".";
                }
            }
        } else {
            // Reemplazar el 0 inicial si es necesario
            if (currentInput.equals("0") && !num.equals("0")) {
                currentInput = num;
            } else if (!currentInput.equals("0")) {
                currentInput += num;
            } else if (currentInput.equals("0") && num.equals("0")) {
                currentInput = "0";
            }
        }
        updateDisplay(currentInput);
    }

    private void selectOperator(String op) {
        if (!currentInput.isEmpty()) {
            firstValue = Double.parseDouble(currentInput);
            operator = op;
            currentInput = "";
            isOperatorPressed = true;
        }
    }

    private void calculate() {
        if (!currentInput.isEmpty() && !operator.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstValue + secondValue;
                    break;
                case "-":
                    result = firstValue - secondValue;
                    break;
                case "*":
                    result = firstValue * secondValue;
                    break;
                case "/":
                    if (secondValue != 0) {
                        result = firstValue / secondValue;
                    } else {
                        updateDisplay("Error");
                        return;
                    }
                    break;
            }

            currentInput = formatResult(result);
            operator = "";
            firstValue = 0;
            updateDisplay(currentInput);
        }
    }

    private String formatResult(double result) {
        // Si el resultado es un entero, mostrarlo sin decimales
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }

    private void restoreValues() {
        currentInput = "";
        operator = "";
        firstValue = 0;
        isOperatorPressed = false;
        updateDisplay("0");
    }

    private void updateDisplay(String text) {
        tvDisplay.setText(text);
    }
}