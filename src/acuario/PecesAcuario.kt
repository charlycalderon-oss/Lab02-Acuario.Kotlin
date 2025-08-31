package acuario

abstract class Pez(val color: String)

interface AccionPez {
    fun comer()
}

class Tiburon : Pez("Gris"), AccionPez {
    override fun comer() {
        println("Caza y come peces")
    }
}

class PezPayaso : Pez("Dorado"), AccionPez {
    override fun comer() {
        println("Come algas")
    }
}