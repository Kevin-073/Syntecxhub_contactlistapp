package com.example.contactlistapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactAdapter(
    private var contactList: ArrayList<Contact>,
    private val context: Context
) : RecyclerView.Adapter<ContactAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name: TextView =
            itemView.findViewById(R.id.txtName)

        val phone: TextView =
            itemView.findViewById(R.id.txtPhone)

        val image: ImageView =
            itemView.findViewById(R.id.imgAvatar)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_contact,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return contactList.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val contact = contactList[position]

        holder.name.text = contact.name
        holder.phone.text = contact.phone
        holder.image.setImageResource(contact.image)

        holder.itemView.setOnClickListener {

            val intent =
                Intent(context, DetailActivity::class.java)

            intent.putExtra("name", contact.name)
            intent.putExtra("phone", contact.phone)
            intent.putExtra("image", contact.image)

            context.startActivity(intent)
        }
    }

    fun filterList(filteredList: ArrayList<Contact>) {
        contactList = filteredList
        notifyDataSetChanged()
    }
}
