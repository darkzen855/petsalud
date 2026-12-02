package com.udh.petsalud.controller;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

import com.udh.petsalud.R;

public class Recordatorios {

    public static final String CANAL = "recordatorios";

    public static void crearCanal(Context context) {
        NotificationChannel canal = new NotificationChannel(CANAL,
                context.getString(R.string.canal_recordatorios), NotificationManager.IMPORTANCE_HIGH);
        context.getSystemService(NotificationManager.class).createNotificationChannel(canal);
    }

    public static void programar(Context context, int codigo, String titulo, String texto,
                                 long cuando, long repetir) {
        Intent intent = new Intent(context, RecordatorioReceiver.class);
        intent.putExtra("codigo", codigo);
        intent.putExtra("titulo", titulo);
        intent.putExtra("texto", texto);
        intent.putExtra("repetir", repetir);
        PendingIntent alarma = PendingIntent.getBroadcast(context, codigo, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        context.getSystemService(AlarmManager.class).setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cuando, alarma);
    }

    public static void cancelar(Context context, int codigo) {
        Intent intent = new Intent(context, RecordatorioReceiver.class);
        PendingIntent alarma = PendingIntent.getBroadcast(context, codigo, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        context.getSystemService(AlarmManager.class).cancel(alarma);
    }
}