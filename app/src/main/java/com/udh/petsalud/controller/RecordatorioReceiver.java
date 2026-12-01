package com.udh.petsalud.controller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class RecordatorioReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        int codigo = intent.getIntExtra("codigo", 0);
        String titulo = intent.getStringExtra("titulo");
        String texto = intent.getStringExtra("texto");
        long repetir = intent.getLongExtra("repetir", 0);

        NotificationCompat.Builder notificacion = new NotificationCompat.Builder(context, Recordatorios.CANAL)
                .setSmallIcon(android.R.drawable.ic_popup_reminder)
                .setContentTitle(titulo)
                .setContentText(texto)
                .setAutoCancel(true);

        NotificationManagerCompat manager = NotificationManagerCompat.from(context);
        if (manager.areNotificationsEnabled()) {
            manager.notify(codigo, notificacion.build());
        }

        if (repetir > 0) {
            Recordatorios.programar(context, codigo, titulo, texto,
                    System.currentTimeMillis() + repetir, repetir);
        }
    }
}