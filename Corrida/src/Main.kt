fun main() {
    val objPista = Pista()
    var opcao : Int
    do{
        println("Corrida de Carros")
        println("1 - Iniciar")
        println("2 - Sair")
        println("Escolha uma opcao: ")

        var opcao = readln().toInt()

        when(opcao) {
            1 -> {
                objPista.CriarPista()
            }

            2 -> {
                break
            }
        }

        println()
    }while(opcao != 2)

}