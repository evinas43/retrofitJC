package campalans.m8.retrofitjc


data class Comment(
    val postId: Int,
    val id: Int,
    val name: String,
    val email: String,
    val body: String
)
data class Post(
    val body: String = "",
    val id: Int? = null,
    val title: String = "",
    val userId: Int = 0

)