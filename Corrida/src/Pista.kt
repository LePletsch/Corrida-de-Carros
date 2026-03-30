import kotlin.random.Random

class Pista {
    fun CriarPista() {
        val objCarro = Carro()
        val objPiloto = Piloto()

        objPiloto.CriarPiloto()
        objPiloto.CriarAdversario()

        Placar(objPiloto, objCarro)
    }

    fun Placar(piloto: Piloto, carro : Carro) {

        val retornaCarro = carro.CriarCarro()

        println("\nPlacar Inicial")
        println("Piloto: ${piloto.nome}")
        println("Habilidade: ${piloto.habilidade}")
        println("Adversários: ${piloto.adversarios.size}")

        println("Iniciando corrida...")

        println("-------------")

        val carroUsuario = retornaCarro.random()
        val scoreUsuario = (carroUsuario?.rapidez ?: 0).toDouble() * piloto.habilidade

        val resultados = mutableListOf<Pair<String, Double>>()

        resultados.add(Pair("${piloto.nome} (Você)", scoreUsuario))

        piloto.adversarios.forEach { item ->
            val mapa = item as Map<String, Int>
            val nome = mapa.keys.first()
            val habilidade = mapa.values.first()

            val carroAdversario = retornaCarro.random().rapidez
            val scoreAdversario = carroAdversario.toDouble() * habilidade

            resultados.add(Pair(nome, scoreAdversario))
        }

        val ranking = resultados.sortedByDescending { it.second }

        println("\nResultado da Corrida")
        ranking.forEachIndexed { index, resultado ->
            val medal = when(index) {
                0 -> "🥇"
                1 -> "🥈"
                2 -> "🥉"
                else -> "${index + 1}º"
            }
            println("$medal ${resultado.first} - Pontuação: ${"%.1f".format(resultado.second)}")
        }

        if (ranking.first().first.contains("(Você)")) {
            println("Você venceu!")
        } else {
            println("Infelizmente voce perdeu!")
        }
    }
}
