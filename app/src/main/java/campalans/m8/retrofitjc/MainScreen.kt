package campalans.m8.retrofitjc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.ui.theme.RetrofitJCTheme
<<<<<<< HEAD
=======
import campalans.m8.retrofitjc.ui.theme.Typography
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*

<<<<<<< HEAD
@Composable
fun MainView(
    comments: List<Comment>,
    modifier: Modifier = Modifier,
    onDelete: (Comment) -> Unit,
    onCreate: () -> Unit,
    onGetOne: () -> Unit,

) {
    Column {

        Text(
            text = "Comentarios",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

=======


@Composable
fun MainView(
    modifier: Modifier = Modifier,
    posts: List<Post>,
    onDelete: (Post) -> Unit,
    onCreate: () -> Unit,
    onGetOne: () -> Unit
) {

    Column(modifier) {

        // 🏷️ TÍTULO
        Text(
            text = "Comprar",
            modifier = Modifier.fillMaxWidth(),
            style = Typography.displayMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 🔘 BOTONES
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
<<<<<<< HEAD
            Button(onClick = onGetOne) { Text("Get 1") }
            Button(onClick = onCreate) { Text("Crear") }
        }

        LazyColumn {
            items(comments) { comment ->
=======
            Button(onClick = onGetOne) {
                Text("Get 1")
            }

            Button(onClick = onCreate) {
                Text("Crear")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 📋 LISTA (igual que antes pero con posts)
        LazyColumn {
            items(posts) { post ->
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {

<<<<<<< HEAD
                    Text(text = comment.name)
                    Text(text = comment.email)
                    Text(text = comment.body)

                    Button(onClick = { onDelete(comment) }) {
=======
                    Text(text = post.title)

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = post.body)

                    Spacer(modifier = Modifier.height(6.dp))

                    Button(onClick = { onDelete(post) }) {
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
                        Text("Eliminar")
                    }
                }

                Divider()
            }
        }
    }
}

<<<<<<< HEAD

=======
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
@Preview(showBackground = true)
@Composable
fun MainViewPreview() {
    RetrofitJCTheme {

<<<<<<< HEAD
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
=======
        val fakePosts = listOf(
            Post(
                body = "Nuevo Pixel disponible en tienda",
                id = 1,
                title = "Compra móvil",
                userId = 1
            ),
            Post(
                body = "Descuento del 20% en iPhone 13",
                id = 2,
                title = "Oferta iPhone",
                userId = 1
            ),
            Post(
                body = "Auriculares con cancelación de ruido",
                id = 3,
                title = "Auriculares",
                userId = 1
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
            )
        )

        MainView(
<<<<<<< HEAD
            comments = fakeComments,
            onDelete = {},
            onCreate = {},
            onGetOne = {},
=======
            modifier = Modifier.padding(top = 24.dp),
            posts = fakePosts,
            onDelete = {},
            onCreate = {},
            onGetOne = {}
>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
        )
    }
}