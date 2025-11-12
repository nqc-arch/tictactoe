package com.example.tictactoe;

import android.annotation.SuppressLint;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.util.Random;

public class GameManager {

    private int turno;

    public GameManager(){
        iniciarJuego();
    }

    public int getTurno(){
        return turno;
    }

    public void setTurno(int turno){
        this.turno  = turno;
    }
    public void iniciarJuego(){
        turno = (int) Math.random();
    }

}
