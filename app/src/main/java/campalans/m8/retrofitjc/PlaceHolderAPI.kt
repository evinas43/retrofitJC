package campalans.m8.retrofitjc
import retrofit2.Response
import retrofit2.http.*

interface PlaceHolderAPI {

        @GET("posts")
        suspend fun getPosts(): List<Post>

        @GET("posts/{id}")
        suspend fun getPost(@Path("id") id: Int): Post

        @POST("posts")
        suspend fun createPost(@Body post: Post): Post

        @DELETE("posts/{id}")
        suspend fun deletePost(@Path("id") id: Int): Response<Unit>

}