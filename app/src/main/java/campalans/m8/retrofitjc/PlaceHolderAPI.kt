package campalans.m8.retrofitjc
import retrofit2.Response
import retrofit2.http.*

interface PlaceHolderAPI {

<<<<<<< HEAD
    @GET("comments")
    suspend fun getComments(): List<Comment>

    @GET("comments/{id}")
    suspend fun getComment(@Path("id") id: Int): Comment

    @POST("comments")
    suspend fun createComment(@Body comment: Comment): Comment

    @DELETE("comments/{id}")
    suspend fun deleteComment(@Path("id") id: Int)
=======
        @GET("posts")
        suspend fun getPosts(): List<Post>

        @GET("posts/{id}")
        suspend fun getPost(@Path("id") id: Int): Post

        @POST("posts")
        suspend fun createPost(@Body post: Post): Post

        @DELETE("posts/{id}")
        suspend fun deletePost(@Path("id") id: Int): Response<Unit>

>>>>>>> 5303cb4463bc4accf785036ea4fa566d217694b3
}