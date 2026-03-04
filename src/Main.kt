//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
data class Requisito (
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

fun main() {
    val listaDeRegras = listOf(
        Requisito("A senha deve ter no mínimo 5 caracteres") {
            it.length >= 5
        },

        Requisito("A senha deve conter pelo menos uma letra maiuscula") {
            it.any {letra -> letra.isUpperCase() }
        },

        Requisito("A senha deve conter pelo menos um número") {
            it.any {numero -> numero.isDigit() }
        },

        Requisito("A senha deve conter a palavra 'kotlin'") {
            it.contains ("kotlin", ignoreCase = true)
        },

        Requisito("A senha deve conter o ano de nascimento da autora") {
            it.contains ("2006")
        },

        Requisito("A senha deve começar com uma letra") {
            it.isNotEmpty () && it.first().isLetter()
        },

        Requisito("A soma de todos os números da senha deve ser exatamente 15") {
            val soma = it.filter { c -> c.isDigit() }
                .map { c -> c.digitToInt() }
                .sum()
            soma == 15
        }

        )
    var SenhaAprovada = false

    var senhaAprovada = false
    do {
        println("\nDigite sua senha:")
        val entrada = readLine() ?: ""

        var erroEncontrado: String? = null

        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ ERRO: $erroEncontrado")
        } else {
            println("✅ SUCESSO! Senha aceita pelo Overlord.")
            senhaAprovada = true
        }

    } while (!senhaAprovada)

    }