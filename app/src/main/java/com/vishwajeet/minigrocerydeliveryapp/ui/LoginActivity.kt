package com.vishwajeet.minigrocerydeliveryapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.vishwajeet.minigrocerydeliveryapp.MainActivity
import com.vishwajeet.minigrocerydeliveryapp.R
import com.vishwajeet.minigrocerydeliveryapp.databinding.ActivityLoginBinding
import com.vishwajeet.minigrocerydeliveryapp.viewmodel.LoginViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: LoginViewModel
    private lateinit var container: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this).get(LoginViewModel::class.java)
        container = binding.loginContainer

        viewModel.loginState.observe(this) { state ->

            container.removeAllViews()

            when (state) {
                0 -> {
                    infalteMobileView()
                }

                1 -> {
                    infalteOtpView()
                }

                2 -> {
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
                }
            }

        }

        viewModel.errorMessage.observe(this) { message ->

        }

        viewModel.navigateToHome.observe(this) { navigate ->
            if (navigate) {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            }

        }

    }

    private fun infalteMobileView() {
        val mobileView = layoutInflater.inflate(R.layout.layout_mobile_input, container, false)
        container.addView(mobileView)

        val btn = mobileView.findViewById<Button>(R.id.btnSendOtp)
        val etMobile = mobileView.findViewById<EditText>(R.id.etMobile)

        btn.setOnClickListener {
            viewModel.validateMobile(etMobile.text.toString())
        }
    }

    private fun infalteOtpView() {
        val otpView = layoutInflater.inflate(R.layout.layout_otp_input, container, false)
        container.addView(otpView)

        val btn = otpView.findViewById<Button>(R.id.btnVerify)
        val etOtp = otpView.findViewById<EditText>(R.id.etOtp)

        btn.setOnClickListener {
            viewModel.verifyOtp(etOtp.text.toString())
        }
    }

}