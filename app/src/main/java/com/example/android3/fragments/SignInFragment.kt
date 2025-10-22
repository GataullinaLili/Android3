package com.example.android3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.android3.MainActivity
import com.example.android3.R

class SignInFragment : Fragment() {

    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonSignIn: Button
    private lateinit var textViewSignUpLink: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_sign_in, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editTextEmail = view.findViewById(R.id.editTextEmail)
        editTextPassword = view.findViewById(R.id.editTextPassword)
        buttonSignIn = view.findViewById(R.id.buttonSignIn)
        textViewSignUpLink = view.findViewById(R.id.textViewSignUpLink)

        textViewSignUpLink.setOnClickListener {
            (activity as? MainActivity)?.navigateToSignUp()
        }

        buttonSignIn.setOnClickListener {
            val email = editTextEmail.text.toString().trim()
            val password = editTextPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(context, "Введите email и пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Фиктивный вход
            if (email == "user@example.com" && password == "123456") {
                (activity as? MainActivity)?.navigateToHome("Анна")
                return@setOnClickListener
            }

            // Проверка из SharedPreferences
            val prefs = requireContext().getSharedPreferences("user_prefs", 0)
            val savedEmail = prefs.getString("user_email", null)
            val savedPassword = prefs.getString("user_password", null)
            val savedName = prefs.getString("user_name", "Пользователь")

            if (email == savedEmail && password == savedPassword) {
                (activity as? MainActivity)?.navigateToHome(savedName ?: "Пользователь")
            } else {
                Toast.makeText(context, "Неверный email или пароль", Toast.LENGTH_SHORT).show()
            }
        }
    }
}