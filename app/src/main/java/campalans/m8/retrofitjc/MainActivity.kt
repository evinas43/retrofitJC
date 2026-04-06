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

                var comments by remember { mutableStateOf(listOf<Comment>()) }

                LaunchedEffect(Unit) {
                    getComments { result ->
                        comments = result
                    }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainView(
                        modifier = Modifier.padding(innerPadding),
                        comments = comments,
                        onDelete = { comment ->
                            deleteComment(comment)
                        },
                        onCreate = {
                            createComment()
                        },
                        onGetOne = {
                            getOneComment()
                        }
                    )
                }
            }
        }
    }


    private fun getComments(onResult: (List<Comment>) -> Unit) {
        lifecycleScope.launch {
            val result = RetroFitInstance.api.getComments().take(10)
            onResult(result)
        }
    }

    private fun getOneComment() {
        lifecycleScope.launch {
            val comment = RetroFitInstance.api.getComment(1)
            Toast.makeText(this@MainActivity, comment.body, Toast.LENGTH_SHORT).show()
        }
    }

    private fun createComment() {
        lifecycleScope.launch {
            val newComment = Comment(
                postId = 1,
                id = 0,
                name = "Nuevo comentario",
                email = "test@test.com",
                body ="creat loremipsum post"
            )

            RetroFitInstance.api.createComment(newComment)

            Toast.makeText(this@MainActivity, "Creado", Toast.LENGTH_SHORT).show()
        }
    }

    private fun deleteComment(comment: Comment) {
        lifecycleScope.launch {
            RetroFitInstance.api.deleteComment(comment.id)
            Toast.makeText(this@MainActivity, "Eliminado", Toast.LENGTH_SHORT).show()
        }
    }
}