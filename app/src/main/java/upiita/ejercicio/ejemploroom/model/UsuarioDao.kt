package upiita.ejercicio.ejemploroom.model

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UsuarioDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(usuario: Usuario)

    @Query("SELECT * FROM usuarios WHERE correo = :correo")
    suspend fun obtenerPorCorreo(correo: String): Usuario?

    @Query("SELECT * FROM usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>?

    @Query("SELECT * FROM usuarios WHERE boleta = :boleta")
    suspend fun obtenerPorBoleta(boleta: String): Usuario? //Puedo contener valores nulos

    @Query("SELECT * FROM usuarios WHERE nombre = :nombre")
    suspend fun obtenerPorNombre(nombre: String): Usuario? //Puedo contener valores nulos
}