package upiita.ejercicio.ejemploroom

import UserRepository
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import upiita.ejercicio.ejemploroom.model.AppDatabase
import upiita.ejercicio.ejemploroom.ui.UserListScreen
import upiita.ejercicio.ejemploroom.ui.theme.EjemploRoomTheme
import upiita.ejercicio.ejemploroom.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "users.db").build()
        val repo = UserRepository(db.usuarioDao())
        val viewModel = UserViewModel(repo)

        setContent {
            MaterialTheme {
                UserListScreen(viewModel)
            }
        }
    }
}