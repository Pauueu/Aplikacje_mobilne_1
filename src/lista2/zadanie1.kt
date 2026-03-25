package lista2

fun main() {
    data class UserInput(val name: String?, val email: String?, val age: String?)
    data class UserProfile(
        var name: String = "",
        var email: String = "",
        var age: Int = 0,
        var isAdult: Boolean = false
    )

    fun buildProfile(input: UserInput?, logs: MutableList<String>): UserProfile? {
        // Run
        input ?: logs.run {
            add("Input is null")
            return null
        }

        val name = input.name?.trim() ?: return null.also { logs.add("Name is null") }

        if (name.length < 3) {
            return null.also { logs.add("Name too short") }
        }



        val email = input.email?.trim()?.lowercase()?.let {
            if (!it.contains("@")) {
                return null.also { logs.add("Invalid email") }
            }

            it
        } ?:  return null.also { logs.add("Invalid is null")  }

        val age  = input.age?.let {
            it.toIntOrNull() ?: return null.also { logs.add("Age is not a number") }
        } ?: return null.also { logs.add("Age is null") }

        val profile = UserProfile().apply {
            this.name = name
            this.email = email
            this.age = age
            this.isAdult = age >= 18
        }

        logs.add("Profile created for $email")
        return profile
    }

    val userInput = UserInput("Paweł", "email@email.pl", "2")

    var profile = buildProfile(userInput, mutableListOf<String>())

    println(profile?.name)
}