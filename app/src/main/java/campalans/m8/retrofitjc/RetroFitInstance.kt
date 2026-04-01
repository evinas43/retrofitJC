package campalans.m8.retrofitjc
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetroFitInstance {

    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val api: PlaceHolderAPI by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PlaceHolderAPI::class.java)
    }
}