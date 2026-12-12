package com.burakturhan.bilgisaklamaprojesi

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.burakturhan.bilgisaklamaprojesi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var alinanKullaniciAdi: String? = null

    // SharedPreferences
    lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        sharedPreferences =
            this.getSharedPreferences("com.burakturhan.bilgisaklamaprojesi", Context.MODE_PRIVATE)

        alinanKullaniciAdi = sharedPreferences.getString("isim", "")
        if (alinanKullaniciAdi == "") {
            binding.textView.text = "İsim: "
        } else {
            binding.textView.text = "İsim: ${alinanKullaniciAdi}"
        }
    }

    fun kaydet(view: View) {
        val kullaniciIsmi = binding.editTextName.text.toString().trim()
        if (kullaniciIsmi == "") {
            Toast.makeText(this@MainActivity, "Lütfen geçerli bir isim giriniz!", Toast.LENGTH_LONG)
                .show()
        } else {
            sharedPreferences.edit().putString("isim", kullaniciIsmi).apply()
            binding.textView.text = "İsim: ${kullaniciIsmi}"
        }
    }

    fun sil(view: View) {
        alinanKullaniciAdi = sharedPreferences.getString("isim", "")
        if (alinanKullaniciAdi != "") {
            sharedPreferences.edit().remove("isim").apply()
            binding.textView.text = "İsim: "
        }
    }
}