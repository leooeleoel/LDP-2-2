package com.example.ldp_2_2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SurveyDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Encuestas.db";
    private static final int DATABASE_VERSION = 2;

    public SurveyDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(SurveyContract.SQL_CREATE_PREGUNTAS);
        db.execSQL(SurveyContract.SQL_CREATE_RESPUESTAS);

        db.execSQL("INSERT INTO preguntas (id_pregunta,texto_pregunta) VALUES (1,'¿Cómo califica la atención de nuestro personal?')");
        db.execSQL("INSERT INTO preguntas (id_pregunta,texto_pregunta) VALUES (2,'¿Recomendaría nuestro servicio?')");
        db.execSQL("INSERT INTO preguntas (id_pregunta,texto_pregunta) VALUES (3,'¿Le gustó los snacks que ofrecimos?')");
        db.execSQL("INSERT INTO preguntas (id_pregunta,texto_pregunta) VALUES (4,'¿Volvería a nuestras instalaciones?')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL(SurveyContract.SQL_DELETE_RESPUESTAS);
        db.execSQL(SurveyContract.SQL_DELETE_PREGUNTAS);

        onCreate(db);
    }
}