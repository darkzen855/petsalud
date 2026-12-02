package com.udh.petsalud.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PetSaludDao {

    @Query("SELECT * FROM mascotas ORDER BY nombre")
    List<Mascota> listarMascotas();

    @Query("SELECT * FROM mascotas WHERE id = :id")
    Mascota buscarMascota(long id);

    @Insert
    void agregarMascota(Mascota mascota);

    @Update
    void actualizarMascota(Mascota mascota);

    @Query("DELETE FROM mascotas WHERE id = :id")
    void eliminarMascota(long id);

    @Query("SELECT * FROM tratamientos WHERE mascota_id IN (SELECT id FROM mascotas) ORDER BY id DESC")
    List<Tratamiento> listarTratamientos();

    @Query("SELECT * FROM tratamientos WHERE mascota_id = :mascotaId ORDER BY id DESC")
    List<Tratamiento> listarTratamientosPorMascota(long mascotaId);

    @Query("SELECT COUNT(*) FROM tratamientos WHERE mascota_id = :mascotaId")
    int contarTratamientos(long mascotaId);

    @Query("SELECT medicamento FROM tratamientos WHERE mascota_id = :mascotaId")
    List<String> listarMedicamentos(long mascotaId);

    @Insert
    long agregarTratamiento(Tratamiento tratamiento);

    @Query("DELETE FROM tratamientos WHERE id = :id")
    void eliminarTratamiento(long id);

    @Query("SELECT * FROM registros_salud WHERE mascota_id IN (SELECT id FROM mascotas) ORDER BY id DESC")
    List<RegistroSalud> listarRegistros();

    @Query("SELECT * FROM registros_salud WHERE mascota_id = :mascotaId ORDER BY id DESC")
    List<RegistroSalud> listarRegistrosPorMascota(long mascotaId);

    @Insert
    void agregarRegistro(RegistroSalud registro);

    @Query("DELETE FROM registros_salud WHERE id = :id")
    void eliminarRegistro(long id);

    @Query("SELECT COUNT(*) FROM usuarios WHERE correo = :correo COLLATE NOCASE")
    int contarCorreo(String correo);

    @Insert
    void agregarUsuario(Usuario usuario);

    @Query("SELECT * FROM usuarios WHERE correo = :correo COLLATE NOCASE AND clave = :clave")
    Usuario iniciarSesion(String correo, String clave);

    @Query("SELECT * FROM consejos WHERE especie = :especie")
    List<Consejo> listarConsejos(String especie);

    @Query("DELETE FROM consejos")
    void borrarConsejos();

    @Insert
    void agregarConsejos(List<Consejo> consejos);
}