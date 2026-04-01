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
import campalans.m8.retrofitjc.ui.theme.Typography
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*


@Preview(showBackground = true)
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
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

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {

                    Text(text = post.title)

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = post.body)

                    Spacer(modifier = Modifier.height(6.dp))

                    Button(onClick = { onDelete(post) }) {
                        Text("Eliminar")
                    }
                }

                Divider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainViewPreview() {
    RetrofitJCTheme {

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
            )
        )

        MainView(
            modifier = Modifier.padding(top = 24.dp),
            posts = fakePosts,
            onDelete = {},
            onCreate = {},
            onGetOne = {}
        )
    }
}