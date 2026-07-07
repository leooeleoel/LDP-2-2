package com.example.ldp_2_2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    LinearLayout layoutPreguntas;
    Button btnGuardar, btnHistorial;

    SurveyDBHelper helper;
    SQLiteDatabase db;

    ArrayList<EditText> respuestas = new ArrayList<>();
    ArrayList<Integer> idsPregunta = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        layoutPreguntas = findViewById(R.id.layoutPreguntas);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnHistorial = findViewById(R.id.btnHistorial);

        helper = new SurveyDBHelper(this);
        db = helper.getReadableDatabase();

        cargarPreguntas();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardarEncuesta();
            }
        });

        btnHistorial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, HistorialActivity.class);
                startActivity(intent);
            }
        });

    }

    private void cargarPreguntas() {

        Cursor cursor = db.rawQuery("SELECT * FROM preguntas", null);

        while (cursor.moveToNext()) {

            int id = cursor.getInt(
                    cursor.getColumnIndexOrThrow("id_pregunta"));

            String pregunta = cursor.getString(
                    cursor.getColumnIndexOrThrow("texto_pregunta"));

            TextView tv = new TextView(this);
            tv.setText(pregunta);
            tv.setTextSize(18);


            EditText et = new EditText(this);
            et.setHint("Escriba su respuesta");


            LinearLayout.LayoutParams paramsTexto =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);

            paramsTexto.setMargins(30, 20, 30, 5);

            tv.setLayoutParams(paramsTexto);


            LinearLayout.LayoutParams paramsRespuesta =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);

            paramsRespuesta.setMargins(30, 5, 30, 25);

            et.setLayoutParams(paramsRespuesta);


            layoutPreguntas.addView(tv);
            layoutPreguntas.addView(et);

            idsPregunta.add(id);
            respuestas.add(et);
        }

        cursor.close();
    }

    private void guardarEncuesta() {

        SQLiteDatabase db = helper.getWritableDatabase();

        for (int i = 0; i < respuestas.size(); i++) {

            ContentValues values = new ContentValues();

            values.put("id_pregunta_fk", idsPregunta.get(i));
            values.put("respuesta_usuario",
                    respuestas.get(i).getText().toString());

            db.insert("respuestas", null, values);
        }

        Toast.makeText(this,
                "Encuesta guardada",
                Toast.LENGTH_SHORT).show();
    }
}