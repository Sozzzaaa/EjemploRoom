import upiita.ejercicio.ejemploroom.model.Usuario
import upiita.ejercicio.ejemploroom.model.UsuarioDao

class UserRepository(private val dao: UsuarioDao) {
    suspend fun insert(user: Usuario) = dao.insertar(user)
    suspend fun getAll() = dao.obtenerUsuarios()
    suspend fun findByEmail(email: String) = dao.obtenerPorCorreo(email)
    suspend fun findByName(name: String) = dao.obtenerPorNombre(name)
    suspend fun findByStudentId(studentId: String) = dao.obtenerPorBoleta(studentId)
}