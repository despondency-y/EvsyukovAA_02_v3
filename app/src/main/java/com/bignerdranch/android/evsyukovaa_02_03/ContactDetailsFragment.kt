package com.bignerdranch.android.evsyukovaa_02_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment

class ContactDetailsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_contact_details, container, false)

        val name = arguments?.getString("name") ?: "Неизвестно"
        val message = arguments?.getString("message") ?: "Нет сообщений"

        val nameView: TextView = view.findViewById(R.id.detail_contact_name)
        val messageView: TextView = view.findViewById(R.id.detail_contact_message)
        val btnBack: ImageButton = view.findViewById(R.id.btn_back_to_chats)

        nameView.text = name
        messageView.text = message

        btnBack.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ChatsFragment())
                .commit()
        }

        return view
    }
}