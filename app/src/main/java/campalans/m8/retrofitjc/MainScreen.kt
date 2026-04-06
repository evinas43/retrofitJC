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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*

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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = onGetOne) { Text("Get 1") }
            Button(onClick = onCreate) { Text("Crear") }
        }

        LazyColumn {
            items(comments) { comment ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {

                    Text(text = comment.name)
                    Text(text = comment.email)
                    Text(text = comment.body)

                    Button(onClick = { onDelete(comment) }) {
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

        MainView(
            comments = fakeComments,
            onDelete = {},
            onCreate = {},
            onGetOne = {},
        )
    }
}