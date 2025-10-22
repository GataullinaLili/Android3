package com.example.android3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.android3.MainActivity
import com.example.android3.R

class HomeFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val welcomeText = view.findViewById<TextView>(R.id.textViewWelcome)
        val logoutButton = view.findViewById<Button>(R.id.buttonLogout)

        val userName = arguments?.getString("USER_NAME") ?: "Пользователь"
        welcomeText.text = "$userName, добро пожаловать!"

        logoutButton.setOnClickListener {
            (activity as? MainActivity)?.navigateToOnboard()
        }
    }
}