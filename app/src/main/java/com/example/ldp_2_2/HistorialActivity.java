package com.example.ldp_2_2;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {

    ListView lista;
    SurveyDBHelper helper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        lista = findViewById(R.id.lista);

        helper = new SurveyDBHelper(this);
        db = helper.getReadableDatabase();

        ArrayList<String> datos = new ArrayList<>();

        Cursor c = db.rawQuery(
                "SELECT fecha_registro,id_pregunta_fk,respuesta_usuario FROM respuestas",
                null);

        while (c.moveToNext()) {

            datos.add(
                    c.getString(0)
                            + " - Pregunta "
                            + c.getInt(1)
                            + " : "
                            + c.getString(2));
        }

        c.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                datos);

        lista.setAdapter(adapter);
    }
}