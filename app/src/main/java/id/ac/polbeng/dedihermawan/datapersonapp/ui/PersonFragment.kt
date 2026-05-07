package id.ac.polbeng.dedihermawan.datapersonapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.polbeng.dedihermawan.datapersonapp.adapter.PersonAdapter
import id.ac.polbeng.dedihermawan.datapersonapp.databinding.FragmentPersonBinding
import id.ac.polbeng.dedihermawan.datapersonapp.response.PersonResponse
import id.ac.polbeng.dedihermawan.datapersonapp.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PersonFragment : Fragment() {

    private var _binding: FragmentPersonBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentPersonBinding.inflate(inflater, container, false)

        binding.rvPerson.layoutManager =
            LinearLayoutManager(requireContext())

        getPersons()

        binding.swipeRefresh.setOnRefreshListener {
            getPersons()
        }

        return binding.root
    }

    private fun getPersons() {

        binding.progressBar.visibility = View.VISIBLE

        val client = ApiConfig
            .getApiService()
            .getPersons()

        client.enqueue(object : Callback<PersonResponse> {

            override fun onResponse(
                call: Call<PersonResponse>,
                response: Response<PersonResponse>
            ) {

                binding.progressBar.visibility = View.GONE
                binding.swipeRefresh.isRefreshing = false

                if (response.isSuccessful) {

                    val data = response.body()?.data

                    val adapter = PersonAdapter(data!!) { person ->

                        val intent = Intent(
                            requireContext(),
                            DetailPersonActivity::class.java
                        )

                        intent.putExtra(
                            "nama",
                            "${person.firstname} ${person.lastname}"
                        )

                        intent.putExtra(
                            "email",
                            person.email
                        )

                        intent.putExtra(
                            "alamat",
                            "${person.address.street}, " +
                                    "${person.address.city}, " +
                                    "${person.address.country}"
                        )

                        intent.putExtra(
                            "image",
                            person.image
                        )

                        intent.putExtra(
                            "phone",
                            person.phone
                        )

                        intent.putExtra(
                            "birthday",
                            person.birthDate
                        )

                        intent.putExtra(
                            "gender",
                            person.gender
                        )

                        intent.putExtra(
                            "website",
                            person.domain
                        )

                        startActivity(intent)

                    }
                    binding.rvPerson.adapter = adapter

                } else {

                    Toast.makeText(
                        requireContext(),
                        "Data gagal dimuat",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            }

            override fun onFailure(
                call: Call<PersonResponse>,
                t: Throwable
            ) {

                binding.progressBar.visibility = View.GONE
                binding.swipeRefresh.isRefreshing = false

                Toast.makeText(
                    requireContext(),
                    t.message,
                    Toast.LENGTH_SHORT
                ).show()

            }

        })

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}