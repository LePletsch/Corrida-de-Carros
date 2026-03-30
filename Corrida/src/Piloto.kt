class Piloto {
    var nome : String = ""
    var habilidade : Double = 0.0

    fun CriarPiloto() {
        println("Digite o nome de seu piloto:")

        this.nome = readln()

        println("Digite a idade de seu piloto:")
        var idade = readln().toInt()

        var verificarHabilidade: Boolean = false
        while (verificarHabilidade == false) {
            println("De 1 a 10, digite o nivel da habilidade de seu piloto: ")
            this.habilidade = readln().toDouble()

            if (habilidade > 10.0) {
                println("Nivel de habilidade invalido!")
            } else {
                println("Piloto ${this.nome} criado com sucesso")
                verificarHabilidade = true
            }
        }

        return
    }

    var adversarios: ArrayDeque<Map<String, Int>> = ArrayDeque()

    fun CriarAdversario(): ArrayDeque<Map<String, Int>> {

        val nomes = listOf("Ana","Jonas","Bruno","Laura","Lucas","Raissa")

        val listaAdversario: ArrayDeque<Map<String, Int>> = ArrayDeque()

        for (nome in nomes) {
            val habilidade = (1..10).random()
            val adversarioMap = mapOf(nome to habilidade)
            listaAdversario.addLast(adversarioMap)
        }

        this.adversarios = listaAdversario
        return listaAdversario
    }
}