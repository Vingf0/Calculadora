package com.example.miapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

//FLORES ORTUÑO IRVI9NG :)
public class Calculadora extends Activity implements View.OnClickListener {
    Button[] btnDigitos = new Button[10];
    boolean pintarPunto = true;
    EditText pantalla;
    double op1, op2, res;
    String operacion = ""; // Variable para guardar la operación actual
    
    // Botones de control y operaciones
    Button btnSuma, btnResta, btnMult, btnDiv, btnPunto, btnIgual, btnLimpiar;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        
        // --- DISEÑO DE LA INTERFAZ ---
        LinearLayout panelPrincipal = new LinearLayout(this);
        panelPrincipal.setBackgroundColor(Color.BLACK);
        panelPrincipal.setOrientation(LinearLayout.VERTICAL);

        // Panel de Pantalla
        LinearLayout panelPantalla = new LinearLayout(this);
        panelPantalla.setOrientation(LinearLayout.VERTICAL);
        panelPantalla.setMinimumHeight(200);

        TextView cuadro = new TextView(this);
        cuadro.setBackgroundColor(Color.BLUE);
        cuadro.setText("Calculadora Básica");
        cuadro.setTextColor(Color.WHITE);
        cuadro.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

        pantalla = new EditText(this);
        pantalla.setTextColor(Color.WHITE);
        pantalla.setTextSize(40);
        pantalla.setMaxLines(1);
        pantalla.setTextAlignment(EditText.TEXT_ALIGNMENT_TEXT_END);

        panelPantalla.addView(cuadro);
        panelPantalla.addView(pantalla);

        // Panel de Controles (Contiene números y operadores)
        LinearLayout panelControles = new LinearLayout(this);
        panelControles.setOrientation(LinearLayout.HORIZONTAL);

        // Panel para Números (Lado izquierdo)
        LinearLayout panelBotones1 = new LinearLayout(this);
        panelBotones1.setOrientation(LinearLayout.VERTICAL);
        panelBotones1.setBackgroundColor(Color.WHITE);

        LinearLayout li1 = new LinearLayout(this);
        LinearLayout li2 = new LinearLayout(this);
        LinearLayout li3 = new LinearLayout(this);
        LinearLayout li4 = new LinearLayout(this);

        // Creación de números 0-9
        for (int i = 0; i <= 9; i++) {
            btnDigitos[i] = new Button(this);
            btnDigitos[i].setText(String.valueOf(i));
            btnDigitos[i].setOnClickListener(this);

            if (i == 0) li4.addView(btnDigitos[i]);
            else if (i <= 3) li3.addView(btnDigitos[i]);
            else if (i <= 6) li2.addView(btnDigitos[i]);
            else li1.addView(btnDigitos[i]);
        }

        btnPunto = new Button(this);
        btnPunto.setText(".");
        btnPunto.setOnClickListener(this);
        
        btnIgual = new Button(this);
        btnIgual.setText("=");
        btnIgual.setBackgroundColor(Color.YELLOW);
        btnIgual.setOnClickListener(this);

        li4.addView(btnPunto);
        li4.addView(btnIgual);

        panelBotones1.addView(li1);
        panelBotones1.addView(li2);
        panelBotones1.addView(li3);
        panelBotones1.addView(li4);

        // Panel para Operaciones (Lado derecho - Verde)
        LinearLayout panelBotones2 = new LinearLayout(this);
        panelBotones2.setOrientation(LinearLayout.VERTICAL);
        panelBotones2.setBackgroundColor(Color.GREEN);

        btnSuma = new Button(this); btnSuma.setText("+");
        btnResta = new Button(this); btnResta.setText("-");
        btnMult = new Button(this); btnMult.setText("*");
        btnDiv = new Button(this); btnDiv.setText("/");
        btnLimpiar = new Button(this); btnLimpiar.setText("C");

        Button[] ops = {btnSuma, btnResta, btnMult, btnDiv, btnLimpiar};
        for (Button bop : ops) {
            bop.setOnClickListener(this);
            panelBotones2.addView(bop);
        }

        // Ensamblar todo
        panelControles.addView(panelBotones1);
        panelControles.addView(panelBotones2);
        panelPrincipal.addView(panelPantalla);
        panelPrincipal.addView(panelControles);

        setContentView(panelPrincipal);
    }

    @Override
    public void onClick(View v) {
        // Lógica para Números
        for (int i = 0; i <= 9; i++) {
            if (v.equals(btnDigitos[i])) {
                pantalla.append(String.valueOf(i));
                return;
            }
        }

        // Lógica para el Punto
        if (v.equals(btnPunto) && pintarPunto) {
            pantalla.append(".");
            pintarPunto = false;
        }

        // Lógica para Limpiar (C)
        if (v.equals(btnLimpiar)) {
            pantalla.setText("");
            op1 = 0; op2 = 0;
            pintarPunto = true;
        }

        // Lógica para Operaciones (Capturan op1)
        if (v.equals(btnSuma) || v.equals(btnResta) || v.equals(btnMult) || v.equals(btnDiv)) {
            try {
                op1 = Double.parseDouble(pantalla.getText().toString());
                operacion = ((Button) v).getText().toString(); // Guardamos el símbolo
                pantalla.setText("");
                pintarPunto = true;
            } catch (Exception e) { /* Evitar crash si está vacío */ }
        }

        // Lógica para el Resultado (Captura op2 y calcula)
        if (v.equals(btnIgual)) {
            try {
                op2 = Double.parseDouble(pantalla.getText().toString());
                switch (operacion) {
                    case "+": res = op1 + op2; break;
                    case "-": res = op1 - op2; break;
                    case "*": res = op1 * op2; break;
                    case "/": 
                        if (op2 != 0) res = op1 / op2; 
                        else { pantalla.setText("Error"); return; }
                        break;
                }
                pantalla.setText(String.valueOf(res));
                pintarPunto = true; // Permitir punto en el nuevo resultado
            } catch (Exception e) { /* Evitar crash */ }
        }
    }
}