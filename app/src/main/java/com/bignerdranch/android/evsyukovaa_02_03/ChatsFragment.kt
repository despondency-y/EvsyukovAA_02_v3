package com.bignerdranch.android.evsyukovaa_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageButton
import android.widget.ListView
import android.widget.TextView
import androidx.fragment.app.Fragment

data class Contact(val name: String, val message: String, val unread: String)

class ChatsFragment : Fragment() {

    private val contacts = listOf(
        Contact("John Joshua", "Thanks for your service", "1"),
        Contact("Chinonso James", "Alright, I will be waiting", ""),
        Contact("Raph Ron", "Thanks for your service", "5"),
        Contact("Joy Ezekiel", "Thanks for your service", ""),
        Contact("Joy Ezekiel", "Thanks for your service", "1")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_chats, container, false)

        val btnBack: ImageButton = view.findViewById(R.id.btn_back)
        val listView: ListView = view.findViewById(R.id.list_chats)

        listView.adapter = ContactAdapter()

        btnBack.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(R.id.fragment_container, LoginFragment()).commit()
        }


        listView.setOnItemClickListener { _, _, position, _ ->
            val selected = contacts[position]

            val bundle = Bundle()
            bundle.putString("name", selected.name)
            bundle.putString("message", selected.message)

            val fragment = ContactDetailsFragment()
            fragment.arguments = bundle

            parentFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).commit()
        }

        return view
    }

    inner class ContactAdapter : BaseAdapter() {
        override fun getCount(): Int = contacts.size
        override fun getItem(position: Int): Any = contacts[position]
        override fun getItemId(position: Int): Long = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
            val row = convertView ?: layoutInflater.inflate(R.layout.item_contact, parent, false)
            val contact = contacts[position]

            row.findViewById<TextView>(R.id.contact_name).text = contact.name
            row.findViewById<TextView>(R.id.contact_message).text = contact.message

            val badgeView = row.findViewById<TextView>(R.id.contact_badge)
            if (contact.unread.isNotEmpty()) {
                badgeView.visibility = View.VISIBLE
                badgeView.text = contact.unread
            } else {
                badgeView.visibility = View.INVISIBLE
            }

            return row
        }
    }
}