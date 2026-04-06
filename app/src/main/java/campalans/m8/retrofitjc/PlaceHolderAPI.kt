package campalans.m8.retrofitjc
import retrofit2.Response
import retrofit2.http.*

interface PlaceHolderAPI {

    @GET("comments")
    suspend fun getComments(): List<Comment>

    @GET("comments/{id}")
    suspend fun getComment(@Path("id") id: Int): Comment

    @POST("comments")
    suspend fun createComment(@Body comment: Comment): Comment

    @DELETE("comments/{id}")
    suspend fun deleteComment(@Path("id") id: Int)
}