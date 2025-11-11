package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        text.setText("Es el turno de ");
    }


    private Button[] listaBotones = {
            findViewById(R.id.northeast),
            findViewById(R.id.north),
            findViewById(R.id.northwest),
            findViewById(R.id.east),
            findViewById(R.id.centro),
            findViewById(R.id.west),
            findViewById(R.id.southeast),
            findViewById(R.id.south),
            findViewById(R.id.southwest)
    };

    private TextView text = findViewById(R.id.informador);
    private static GameManager gameManager = new GameManager();
    private View.OnClickListener listenerCasilla = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Button source = (Button) v;
            if (gameManager.getTurno() == 0){
                source.setText("");
            }
        }

    };
    private View.OnClickListener listenerReiniciar = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            gameManager.iniciarJuego();
        }

    };
}