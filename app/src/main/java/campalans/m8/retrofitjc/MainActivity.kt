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

                var comments by remember {
                    mutableStateOf(listOf<Comment>())
                }

                var posts by remember {
                    mutableStateOf(listOf<Post>())
                }

                LaunchedEffect(Unit) {

                    getComments { result ->
                        comments = result
                    }

                    getPosts { result ->
                        posts = result
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    MainView(

                        modifier = Modifier.padding(innerPadding),

                        comments = comments,
                        posts = posts,

                        onDeleteComment = { comment ->
                            deleteComment(comment)
                        },

                        onCreateComment = {
                            createComment()
                        },

                        onGetOneComment = {
                            getOneComment()
                        },

                        onDeletePost = { post ->
                            deletePost(post)
                        },

                        onCreatePost = {
                            createPost()
                        },

                        onGetOnePost = {
                            getOnePost()
                        }
                    )
                }
            }
        }
    }

    // COMMENTS

    private fun getComments(
        onResult: (List<Comment>) -> Unit
    ) {

        lifecycleScope.launch {

            val result = RetroFitInstance.api
                .getComments()
                .take(10)

            onResult(result)
        }
    }

    private fun getOneComment() {

        lifecycleScope.launch {

            val comment = RetroFitInstance.api.getComment(1)

            Toast.makeText(
                this@MainActivity,
                comment.body,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun createComment() {

        lifecycleScope.launch {

            val newComment = Comment(
                postId = 1,
                id = 0,
                name = "Nuevo comentario",
                email = "test@test.com",
                body = "create lorem ipsum post"
            )

            RetroFitInstance.api.createComment(newComment)

            Toast.makeText(
                this@MainActivity,
                "Comentario creado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun deleteComment(comment: Comment) {

        lifecycleScope.launch {

            RetroFitInstance.api.deleteComment(comment.id)

            Toast.makeText(
                this@MainActivity,
                "Comentario eliminado",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // POSTS

    private fun getPosts(
        onResult: (List<Post>) -> Unit
    ) {

        lifecycleScope.launch {

            try {

                val result = RetroFitInstance.api
                    .getPosts()
                    .take(10)

                onResult(result)

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

    private fun getOnePost() {

        lifecycleScope.launch {

            try {

                val post = RetroFitInstance.api.getPost(1)

                Toast.makeText(
                    this@MainActivity,
                    "GET OK: ${post.title}",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {

                Toast.makeText(
                    this@MainActivity,
                    "Error GET",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun createPost() {

        lifecycleScope.launch {

            try {

                val newPost = Post(
                    userId = 1,
                    id = null,
                    title = "Evento Android 🚀",
                    body = "Creado desde la app correctamente"
                )

                RetroFitInstance.api.createPost(newPost)

                Toast.makeText(
                    this@MainActivity,
                    "Post creado",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {

                Toast.makeText(
                    this@MainActivity,
                    "Error al crear",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun deletePost(post: Post) {

        lifecycleScope.launch {

            try {

                RetroFitInstance.api.deletePost(post.id ?: 0)

                Toast.makeText(
                    this@MainActivity,
                    "Post eliminado",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {

                Toast.makeText(
                    this@MainActivity,
                    "Error al eliminar",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}

