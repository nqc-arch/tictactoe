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

        text = findViewById(R.id.informador);
        text.setText("Es el turno de  X");

        listaBotones = new Button[] {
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

        for (Button btn : listaBotones) {
            btn.setOnClickListener(listenerCasilla);
        }

        Button reiniciarBtn = findViewById(R.id.restartButton);
        reiniciarBtn.setOnClickListener(listenerReiniciar);
    }

    private TextView text;
    private Button[] listaBotones;

    private static GameManager gameManager = new GameManager();
    private View.OnClickListener listenerCasilla = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Button source = (Button) v;
            if (source.getText().equals("")) {
                source.setText("X");
                if(comprobarBotones()){
                    text.setText("El juego se ha terminado");
                }
            }
        }

    };

    private boolean comprobarBotones(){
        Character[] pos = new Character[listaBotones.length];
        for (int i=0 ; i < pos.length ; i++){
            if (!listaBotones[i].getText().isEmpty()) {
                pos[i] = listaBotones[i].getText().charAt(0);
            }
        }
        if(pos[1] == pos[2] && pos[1] == pos[3]){
            return true;
        }
        if(pos[1]==pos[4] && pos[1]==pos[7]){
            return true;
        }
        if (pos[2] == pos[5] && pos[2]==pos[8]){
            return true;
        }
        if(pos[3] == pos[6] && pos[3]==pos[9]){
            return true;
        }
        if(pos[4] == pos[5] && pos[4]==pos[6]){
            return true;
        }
        if (pos[6] == pos[7] && pos[6]==pos[8]){
            return true;
        }
        if(pos[1]==pos[5] && pos[1]==pos[9]){
            return  true;
        }
        if(pos[3] == pos[5] && pos[3]==pos[6]){
            return true;
        }
        return false;
    }
    private View.OnClickListener listenerReiniciar = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            for (Button btn : listaBotones) {
                btn.setText("");
                text.setText("Es el turno de X");
            }
        }
    };
}