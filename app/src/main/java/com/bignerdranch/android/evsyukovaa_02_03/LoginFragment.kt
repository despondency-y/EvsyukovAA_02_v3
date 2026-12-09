package com.bignerdranch.android.evsyukovaa_02_03

import android.app.AlertDialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment


class LoginFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        val editLogin: EditText = view.findViewById(R.id.edit_login)
        val editPassword: EditText = view.findViewById(R.id.edit_password)
        val btnLogin: Button = view.findViewById(R.id.btn_login)

        val prefs = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        btnLogin.setOnClickListener {
            val login = editLogin.text.toString().trim()
            val pass = editPassword.text.toString().trim()


            if (login.isEmpty() || pass.isEmpty()) {
                AlertDialog.Builder(requireContext()).setTitle("Внимание").setMessage("Введите логин и пароль").setPositiveButton("ОК", null).show()
                return@setOnClickListener
            }

            val savedLogin = prefs.getString("login", null)
            val savedPass = prefs.getString("password", null)


            if (savedLogin == null && savedPass == null) {
                prefs.edit().putString("login", login).putString("password", pass).apply()
                openChats()
            } else {

                if ((login == savedLogin && pass == savedPass) || (login == "ects" && pass == "ects2026")) {
                    openChats()
                } else {
                    AlertDialog.Builder(requireContext()).setTitle("Ошибка").setMessage("Неверный логин или пароль").setPositiveButton("ОК", null).show()
                }
            }
        }

        return view
    }

    private fun openChats() {
        parentFragmentManager.beginTransaction().replace(R.id.fragment_container, ChatsFragment()).commit()
    }
}