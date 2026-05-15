package campalans.m8.retrofitjc
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme

@Composable
fun MainView(

    modifier: Modifier = Modifier,

    comments: List<Comment>,
    posts: List<Post>,

    onDeleteComment: (Comment) -> Unit,
    onCreateComment: () -> Unit,
    onGetOneComment: () -> Unit,

    onDeletePost: (Post) -> Unit,
    onCreatePost: () -> Unit,
    onGetOnePost: () -> Unit

) {

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // COMMENTS

        item {

            Text(
                text = "Comentarios",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Button(onClick = onGetOneComment) {
                    Text("Get Comment")
                }

                Button(onClick = onCreateComment) {
                    Text("Crear Comment")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(comments) { comment ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(text = comment.name)

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = comment.email)

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = comment.body)

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            onDeleteComment(comment)
                        }
                    ) {
                        Text("Eliminar")
                    }
                }
            }
        }

        // POSTS

        item {

            Spacer(modifier = Modifier.height(24.dp))

            Divider()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Posts",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Button(onClick = onGetOnePost) {
                    Text("Get Post")
                }

                Button(onClick = onCreatePost) {
                    Text("Crear Post")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(posts) { post ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(text = post.title)

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = post.body)

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            onDeletePost(post)
                        }
                    ) {
                        Text("Eliminar")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainViewPreview() {

    RetrofitJCTheme {

        val fakeComments = listOf(

            Comment(
                postId = 1,
                id = 1,
                name = "Juan",
                email = "juan@test.com",
                body = "Este es un comentario"
            ),

            Comment(
                postId = 1,
                id = 2,
                name = "Maria",
                email = "maria@test.com",
                body = "Otro comentario"
            )
        )

        val fakePosts = listOf(

            Post(
                body = "Nuevo Pixel disponible en tienda",
                id = 1,
                title = "Compra móvil",
                userId = 1
            ),

            Post(
                body = "Descuento del 20% en iPhone",
                id = 2,
                title = "Oferta iPhone",
                userId = 1
            )
        )

        MainView(

            comments = fakeComments,
            posts = fakePosts,

            onDeleteComment = {},
            onCreateComment = {},
            onGetOneComment = {},

            onDeletePost = {},
            onCreatePost = {},
            onGetOnePost = {},

            modifier = Modifier.padding(top = 24.dp)
        )
    }
}

