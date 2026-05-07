package id.ac.polbeng.dedihermawan.datapersonapp.response

import com.google.gson.annotations.SerializedName
import id.ac.polbeng.dedihermawan.datapersonapp.model.PersonItem

data class PersonResponse(

	@SerializedName("data")
	val data: List<PersonItem>

)