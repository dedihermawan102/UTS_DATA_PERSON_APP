package id.ac.polbeng.dedihermawan.datapersonapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.bumptech.glide.Glide
import id.ac.polbeng.dedihermawan.datapersonapp.R
import id.ac.polbeng.dedihermawan.datapersonapp.databinding.ActivityDetailPersonBinding

class DetailPersonActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailPersonBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // FULLSCREEN
        WindowCompat.setDecorFitsSystemWindows(window, false)

        WindowInsetsControllerCompat(
            window,
            window.decorView
        ).let { controller ->

            controller.hide(WindowInsetsCompat.Type.statusBars())

            controller.systemBarsBehavior =
                WindowInsetsControllerCompat
                    .BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        binding = ActivityDetailPersonBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // AMBIL DATA DARI INTENT
        val nama = intent.getStringExtra("nama")
        val email = intent.getStringExtra("email")
        val alamat = intent.getStringExtra("alamat")
        val image = intent.getStringExtra("image")

        val phone = intent.getStringExtra("phone")
        val birthday = intent.getStringExtra("birthday")
        val gender = intent.getStringExtra("gender")
        val website = intent.getStringExtra("website")

        // SET DATA
        binding.tvName.text = nama
        binding.tvEmail.text = email
        binding.tvAddress.text = alamat

        binding.tvPhone.text = phone
        binding.tvBirthday.text = birthday
        binding.tvGender.text = gender
        binding.tvWebsite.text = website

        // LOAD FOTO
        Glide.with(this)
            .load(image)
            .placeholder(R.drawable.ic_person)
            .error(R.drawable.ic_person)
            .circleCrop()
            .into(binding.imgPhoto)
    }
}