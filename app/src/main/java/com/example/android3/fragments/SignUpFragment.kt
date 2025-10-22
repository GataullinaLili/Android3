package com.example.android3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.android3.MainActivity
import com.example.android3.R

class SignUpFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_sign_up, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = view.findViewById<EditText>(R.id.editTextName)
        val email = view.findViewById<EditText>(R.id.editTextEmail)
        val password = view.findViewById<EditText>(R.id.editTextPassword)
        val signUp = view.findViewById<Button>(R.id.buttonSignUp)
        val signInLink = view.findViewById<TextView>(R.id.textViewSignInLink)

        signInLink.setOnClickListener {
            (activity as? MainActivity)?.onBackPressed()
        }

        signUp.setOnClickListener {
            val n = name.text.toString().trim()
            val e = email.text.toString().trim()
            val p = password.text.toString().trim()

            if (n.isEmpty() || e.isEmpty() || p.isEmpty()) {
                Toast.makeText(context, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (p.length < 6) {
                Toast.makeText(context, "Пароль должен быть не менее 6 символов", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!e.endsWith("@mail.ru") && !e.endsWith("@gmail.com") && !e.endsWith("@yandex.ru")) {
                Toast.makeText(context, "Разрешены только @mail.ru, @gmail.com, @yandex.ru", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Сохраняем в SharedPreferences
            val prefs = requireContext().getSharedPreferences("user_prefs", 0)
            prefs.edit()
                .putString("user_name", n)
                .putString("user_email", e)
                .putString("user_password", p)
                .apply()

            Toast.makeText(context, "Регистрация успешна!", Toast.LENGTH_SHORT).show()
            (activity as? MainActivity)?.navigateToSignIn()
        }
    }
}