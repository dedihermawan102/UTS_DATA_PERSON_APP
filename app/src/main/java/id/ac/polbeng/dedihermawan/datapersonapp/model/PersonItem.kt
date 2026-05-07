package id.ac.polbeng.dedihermawan.datapersonapp.model

import com.google.gson.annotations.SerializedName

data class PersonItem(

    @SerializedName("firstname")
    val firstname: String,

    @SerializedName("lastname")
    val lastname: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("phone")
    val phone: String,

    @SerializedName("birthday")
    val birthDate: String,

    @SerializedName("gender")
    val gender: String,

    @SerializedName("website")
    val domain: String,

    @SerializedName("address")
    val address: Address

)