package com.example.android3.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.example.android3.MainActivity
import com.example.android3.R

class OnboardFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_onboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.buttonSignIn).setOnClickListener {
            (activity as? MainActivity)?.navigateToSignIn()
        }

        view.findViewById<Button>(R.id.buttonSignUp).setOnClickListener {
            (activity as? MainActivity)?.navigateToSignUp()
        }
    }
}