package com.example.contactlistapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.SearchView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter

    private val contactList = ArrayList<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        contactList.add(
            Contact(
                "Kevin",
                "9876543210",
                R.mipmap.ic_launcher_round
            )
        )

        contactList.add(
            Contact(
                "John",
                "9876543211",
                R.mipmap.ic_launcher_round
            )
        )

        contactList.add(
            Contact(
                "David",
                "9876543212",
                R.mipmap.ic_launcher_round
            )
        )

        adapter =
            ContactAdapter(contactList, this)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        recyclerView.adapter = adapter

        val searchView =
            findViewById<SearchView>(R.id.searchView)

        searchView.setOnQueryTextListener(
            object : SearchView.OnQueryTextListener {

                override fun onQueryTextSubmit(
                    query: String?
                ): Boolean {
                    return false
                }

                override fun onQueryTextChange(
                    newText: String?
                ): Boolean {

                    filter(newText)

                    return true
                }
            })
    }

    private fun filter(text: String?) {

        val filteredList = ArrayList<Contact>()

        for (item in contactList) {

            if (item.name.lowercase()
                    .contains(text.toString().lowercase())
            ) {
                filteredList.add(item)
            }
        }

        adapter.filterList(filteredList)
    }
}