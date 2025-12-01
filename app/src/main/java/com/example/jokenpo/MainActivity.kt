package com.example.jokenpo

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun selecionarPedra(view: View) {
        jogar("pedra")
    }

    fun selecionarPapel(view: View) {
        jogar("papel")
    }

    fun selecionarTesoura(view: View) {
        jogar("tesoura")
    }

    fun jogar(escolhaUsuario: String) {

        // 1. Gerar escolha aleatória do App
        // 0 = pedra, 1 = papel, 2 = tesoura
        val numero = Random().nextInt(3)
        val opcoes = listOf("pedra", "papel", "tesoura")
        val escolhaApp = opcoes[numero]

        // 2. Mudar a imagem do App na tela
        val imagemApp = findViewById<ImageView>(R.id.imagePadrao)

        when (escolhaApp) {
            "pedra" -> imagemApp.setImageResource(R.drawable.pedra)
            "papel" -> imagemApp.setImageResource(R.drawable.papel)
            "tesoura" -> imagemApp.setImageResource(R.drawable.tesoura)
        }

        // 3. Verificar vencedor
        val textoResultado = findViewById<TextView>(R.id.textResultado)

        if (
            (escolhaApp == "pedra" && escolhaUsuario == "tesoura") ||
            (escolhaApp == "papel" && escolhaUsuario == "pedra") ||
            (escolhaApp == "tesoura" && escolhaUsuario == "papel")
        ) {
            textoResultado.text = "Você perdeu! :("
            textoResultado.setTextColor(getColor(android.R.color.holo_red_dark))
        } else if (
            (escolhaUsuario == "pedra" && escolhaApp == "tesoura") ||
            (escolhaUsuario == "papel" && escolhaApp == "pedra") ||
            (escolhaUsuario == "tesoura" && escolhaApp == "papel")
        ) {
            textoResultado.text = "Você ganhou! :)"
            textoResultado.setTextColor(getColor(android.R.color.holo_green_dark))
        } else {
            textoResultado.text = "Empate!"
            textoResultado.setTextColor(getColor(android.R.color.darker_gray))
        }
    }
}