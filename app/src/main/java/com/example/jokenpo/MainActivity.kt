package com.example.jokenpo

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Random

class MainActivity : AppCompatActivity() {

    // Variáveis globais para guardar o placar
    var vitoriasUsuario = 0
    var vitoriasApp = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    // --- MÉTODOS DOS BOTÕES (Pedra, Papel, Tesoura) ---
    // Estes nomes devem ser iguais aos do "android:onClick" no XML

    fun selecionarPedra(view: View) {
        jogar("pedra")
    }

    fun selecionarPapel(view: View) {
        jogar("papel")
    }

    fun selecionarTesoura(view: View) {
        jogar("tesoura")
    }

    // --- BOTÃO DE REINICIAR ---
    fun reiniciarJogo(view: View) {
        vitoriasUsuario = 0
        vitoriasApp = 0

        // Reseta os textos na tela
        findViewById<TextView>(R.id.textPlacarVoce).text = "0"
        findViewById<TextView>(R.id.textPlacarApp).text = "0"

        val textoResultado = findViewById<TextView>(R.id.textResultado)
        textoResultado.text = "Faça sua escolha!"
        textoResultado.setTextColor(Color.parseColor("#374151")) // Cor cinza escuro

        // Deixa as imagens de batalha transparentes (apagadas)
        findViewById<ImageView>(R.id.imageJogadaPlayer).alpha = 0.3f
        findViewById<ImageView>(R.id.imageJogadaApp).alpha = 0.3f
    }

    // --- LÓGICA PRINCIPAL DO JOGO ---
    fun jogar(escolhaUsuario: String) {

        // 1. SORTEIO DO APP (0, 1 ou 2)
        val opcoes = listOf("pedra", "papel", "tesoura")
        val numeroAleatorio = Random().nextInt(3)
        val escolhaApp = opcoes[numeroAleatorio]

        // 2. MOSTRAR AS IMAGENS DA BATALHA (O X vs Y)
        val imagemApp = findViewById<ImageView>(R.id.imageJogadaApp)
        val imagemPlayer = findViewById<ImageView>(R.id.imageJogadaPlayer)

        // Tira a transparência para mostrar as imagens ativas
        imagemApp.alpha = 1.0f
        imagemPlayer.alpha = 1.0f

        // Configura a imagem do JOGADOR
        when (escolhaUsuario) {
            "pedra" -> imagemPlayer.setImageResource(R.drawable.pedra)
            "papel" -> imagemPlayer.setImageResource(R.drawable.papel)
            "tesoura" -> imagemPlayer.setImageResource(R.drawable.tesoura)
        }

        // Configura a imagem do APP
        when (escolhaApp) {
            "pedra" -> imagemApp.setImageResource(R.drawable.pedra)
            "papel" -> imagemApp.setImageResource(R.drawable.papel)
            "tesoura" -> imagemApp.setImageResource(R.drawable.tesoura)
        }

        // 3. VERIFICAR QUEM GANHOU E ATUALIZAR PLACAR
        val textoResultado = findViewById<TextView>(R.id.textResultado)
        val textoPlacarVoce = findViewById<TextView>(R.id.textPlacarVoce)
        val textoPlacarApp = findViewById<TextView>(R.id.textPlacarApp)

        if (
            (escolhaApp == "pedra" && escolhaUsuario == "tesoura") ||
            (escolhaApp == "papel" && escolhaUsuario == "pedra") ||
            (escolhaApp == "tesoura" && escolhaUsuario == "papel")
        ) {
            // USUÁRIO PERDEU
            textoResultado.text = "Você perdeu! App foi de $escolhaApp"
            textoResultado.setTextColor(Color.parseColor("#EF4444")) // Vermelho

            vitoriasApp++
            textoPlacarApp.text = vitoriasApp.toString()

        } else if (
            (escolhaUsuario == "pedra" && escolhaApp == "tesoura") ||
            (escolhaUsuario == "papel" && escolhaApp == "pedra") ||
            (escolhaUsuario == "tesoura" && escolhaApp == "papel")
        ) {
            // USUÁRIO GANHOU
            textoResultado.text = "Você ganhou! App foi de $escolhaApp"
            textoResultado.setTextColor(Color.parseColor("#3B82F6")) // Azul

            vitoriasUsuario++
            textoPlacarVoce.text = vitoriasUsuario.toString()

        } else {
            // EMPATE
            textoResultado.text = "Empate! Ambos foram de $escolhaApp"
            textoResultado.setTextColor(Color.GRAY) // Cinza
        }
    }
}