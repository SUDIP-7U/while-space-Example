package Domain

fun main() {

    val thought = "some one"

    while (true) {
        println("apni akon ki cinta korchen? ")
        val input = readln().trim().lowercase().replace("\\s+".toRegex(), " ")

        if (input == thought.lowercase()) {
            println("you choose suffering by addicted thinking of someone")
            continue
        } else {
            println("valo kono  kicu niya cinta korben na")
        }
    }
}