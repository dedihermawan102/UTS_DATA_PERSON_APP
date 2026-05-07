package id.ac.polbeng.dedihermawan.datapersonapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import id.ac.polbeng.dedihermawan.datapersonapp.databinding.PersonItemBinding
import id.ac.polbeng.dedihermawan.datapersonapp.model.PersonItem
import id.ac.polbeng.dedihermawan.datapersonapp.R


class PersonAdapter(
    private val listPerson: List<PersonItem>,
    private val onClick: (PersonItem) -> Unit
) : RecyclerView.Adapter<PersonAdapter.ViewHolder>() {

    class ViewHolder(val binding: PersonItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = PersonItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)

    }

    override fun getItemCount(): Int = listPerson.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val person = listPerson[position]

        holder.binding.tvName.text =
            "${person.firstname} ${person.lastname}"

        holder.binding.tvEmail.text =
            person.email

        Glide.with(holder.itemView.context)
            .load(person.image)
            .placeholder(R.drawable.ic_person)
            .error(R.drawable.ic_person)
            .circleCrop()
            .into(holder.binding.imgPhoto)

        holder.itemView.setOnClickListener {
            onClick(person)
        }

    }

}