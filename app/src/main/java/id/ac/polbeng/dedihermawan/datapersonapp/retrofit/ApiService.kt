package id.ac.polbeng.dedihermawan.datapersonapp.retrofit

import id.ac.polbeng.dedihermawan.datapersonapp.response.PersonResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("api/v2/persons?_quantity=10&_locale=id_ID&_gender=male")
    fun getPersons(): Call<PersonResponse>

}