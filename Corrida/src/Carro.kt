data class Carro ( var seq : Int = 0, var rapidez : Int = 0){
    fun CriarCarro(): List<Carro> {
        var listaCarros  = mutableListOf<Carro>()
        var numeroCarro : Int = 0

        for (i in 1..7) {
            var velocidade : Int = (60..100).random()
            var aceleracao : Int = (1..4).random()
            var resistencia : Int = (1..6).random()

            var velocidadeAtual : Int = velocidade * aceleracao / resistencia
            numeroCarro += 1

            listaCarros.add(Carro(seq = numeroCarro, rapidez = velocidadeAtual))

        }
        return listaCarros.sortedByDescending { it.rapidez }
    }
}