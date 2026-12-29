package pt.uptomar.dam2026.nomeutempo.retrofit.service

import pt.uptomar.dam2026.nomeutempo.modelo.Local
import pt.uptomar.dam2026.nomeutempo.modelo.Token
import pt.uptomar.dam2026.nomeutempo.modelo.APIResult
import retrofit2.Call
import retrofit2.http.*

interface LocalService {

    @FormUrlEncoded
    @POST("API/login.php")
    fun login(
        @Field("username") username: String?,
        @Field("password") password: String?
    ): Call<Token>

    @FormUrlEncoded
    @POST("API/register.php")
    fun registar(
        @Field("username") username: String?,
        @Field("password") password: String?
    ): Call<Token>

    @GET("API/getLocais.php")
    fun listLocais(@Header("Authorization") token: String): Call<List<Local>>

    @FormUrlEncoded
    @POST("API/addFotografia.php")
    fun addFotografia(
        @Field("local_id") localId: Int,
        @Field("imagem") imagem: String,
        @Field("comentario") comentario: String?
    ): Call<APIResult>
}