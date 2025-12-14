package KotlinLanguageBasics

class KotlinSyntax{
   fun main() {

    val name = "Marina"      // immutable
    var age = 20             // mutable
    var nickname: String? = null   // nullable

    println(name)
    println(age)

    println(nickname?.length)   // safe call (no crash)

    nickname = "Rena"
    println(nickname?.length)   // prints length safely

    println(getWelcomeMessage("Marina"))
 }

    fun getWelcomeMessage(user: String): String {
        return "Welcome, user!"
    }
}