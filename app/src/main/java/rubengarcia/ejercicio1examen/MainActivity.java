package rubengarcia.ejercicio1examen;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText txtPeso;

    private Spinner spSpinner;

    private Button btnEnviar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();


        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double peso = Double.parseDouble(txtPeso.getText().toString());
                String opcionSeleccionada = spSpinner.getSelectedItem().toString();


            }
        });


    }

    private void inicializarVistas() {
        txtPeso = findViewById(R.id.editTextNumberDecimal);
        spSpinner = findViewById(R.id.spinner2);
        btnEnviar = findViewById(R.id.button);
    }
}