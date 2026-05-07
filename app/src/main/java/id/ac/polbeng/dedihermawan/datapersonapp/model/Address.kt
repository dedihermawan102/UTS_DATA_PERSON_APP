package id.ac.polbeng.dedihermawan.datapersonapp.model

import com.google.gson.annotations.SerializedName

data class Address(

    @SerializedName("street")
    val street:String,

    @SerializedName("city")
    val city:String,

    @SerializedName("zipcode")
    val zipcode:String,

    @SerializedName("country")
    val country:String

)