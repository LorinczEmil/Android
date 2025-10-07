
fun main() {
    println("Initializing Kotlin Quiz Application...")

    val repository = ItemRepository()
    val service = ItemService(repository)
    val controller = ItemController(service)

    println("Total questions available: ${repository.size()}")

    while (true) {
        println("\n=== Kotlin Quiz Menu ===")
        println("1. Start Quiz (random order, all questions)")
        println("2. Exit")
        print("Choose an option: ")

        when (readLine()?.trim()) {
            "1" -> {
                if (repository.size() == 0) {
                    println("⚠️ No questions available.")
                } else {
                    controller.quiz(repository.size()) // minden kérdés, random sorrendben
                }
            }
            "2" -> {
                println("Thank you for playing! Goodbye!")
                return
            }
            else -> println("Invalid option. Please choose 1 or 2.")
        }
    }
}
