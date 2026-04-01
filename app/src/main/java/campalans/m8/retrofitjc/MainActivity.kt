package campalans.m8.retrofitjc

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RetrofitJCTheme {

                var posts by remember { mutableStateOf(listOf<Post>()) }

                // ✅ SOLO se ejecuta una vez (IMPORTANTE)
                LaunchedEffect(Unit) {
                    getPosts { result ->
                        posts = result
                    }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(
                        Modifier.padding(innerPadding),
                        posts = posts,
                        onDelete = { post ->
                            deletePost(post)
                        },
                        onCreate = {
                            createPost()
                        },
                        onGetOne = {
                            getOnePost()
                        }
                    )
                }
            }
        }
    }

    // 🔥 GET ALL
    private fun getPosts(onResult: (List<Post>) -> Unit) {
        lifecycleScope.launch {
            try {
                val result = RetroFitInstance.api.getPosts().take(10) // ✅ corregido
                onResult(result)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // 🔍 GET ONE
    private fun getOnePost() {
        lifecycleScope.launch {
            try {
                val post = RetroFitInstance.api.getPost(1) // ✅ corregido
                Toast.makeText(this@MainActivity, "GET OK: ${post.title}", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error GET", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ➕ CREATE
    private fun createPost() {
        lifecycleScope.launch {
            try {
                val newPost = Post(
                    userId = 1,
                    id = null,
                    title = "Evento Android 🚀",
                    body = "Creado desde la app correctamente"
                )

                RetroFitInstance.api.createPost(newPost) // ✅ corregido

                Toast.makeText(this@MainActivity, "Creado correctamente", Toast.LENGTH_SHORT).show()

            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error al crear", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ❌ DELETE
    private fun deletePost(post: Post) {
        lifecycleScope.launch {
            try {
                RetroFitInstance.api.deletePost(post.id ?: 0) // ✅ corregido

                Toast.makeText(this@MainActivity, "Eliminado", Toast.LENGTH_SHORT).show()

            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error al eliminar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}