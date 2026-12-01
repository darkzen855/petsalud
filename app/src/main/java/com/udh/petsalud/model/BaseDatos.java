package com.udh.petsalud.model;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {Mascota.class, Tratamiento.class, Usuario.class, RegistroSalud.class, Consejo.class},
        version = 1, exportSchema = false)
public abstract class BaseDatos extends RoomDatabase {

    private static BaseDatos instancia;

    public abstract PetSaludDao dao();

    public static BaseDatos obtener(Context context) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(context.getApplicationContext(), BaseDatos.class, "petsalud-room.db")
                    .allowMainThreadQueries()
                    .addCallback(new Callback() {
                        @Override
                        public void onCreate(@NonNull SupportSQLiteDatabase db) {
                            datosIniciales(db);
                        }
                    })
                    .build();
        }
        return instancia;
    }

    private static void datosIniciales(SupportSQLiteDatabase db) {
        db.execSQL("INSERT INTO usuarios (nombre, correo, clave) "
                + "VALUES ('Victor', 'demo@petsalud.com', '123456')");

        db.execSQL("INSERT INTO consejos (especie, texto) VALUES "
                + "('Perro', 'Sácalo a pasear al menos 30 minutos al día.'), "
                + "('Perro', 'Desparasítalo cada 3 meses.'), "
                + "('Perro', 'Nunca le des chocolate, uvas ni cebolla.'), "
                + "('Gato', 'Limpia su arenero todos los días.'), "
                + "('Gato', 'Cepilla su pelo una vez por semana.'), "
                + "('Gato', 'Ten siempre agua fresca a su alcance.'), "
                + "('Ave', 'Cambia el agua y la comida de la jaula a diario.'), "
                + "('Ave', 'Evita corrientes de aire y humo cerca de la jaula.'), "
                + "('Conejo', 'Dale heno ilimitado para cuidar sus dientes.'), "
                + "('Conejo', 'No lo cargues de las orejas.'), "
                + "('General', 'Lleva a tu mascota al veterinario una vez al año.'), "
                + "('General', 'Mantén al día su carné de vacunas.'), "
                + "('General', 'Dale una dieta adecuada a su especie y edad.')");
    }
}