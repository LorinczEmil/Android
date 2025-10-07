class ItemController(private val itemService: ItemService) {
    fun quiz(numberOfQuestions: Int) {
        // Véletlenszerűen kiválasztott kérdések, majd átkeverjük őket is
        val selectedItems = itemService.selectRandomItems(numberOfQuestions).shuffled()

        var score = 0
        for ((index, item) in selectedItems.withIndex()) {
            println("\nQuestion ${index + 1}: ${item.question}")

            // Véletlenszerű sorrend a válaszoknak
            val shuffledAnswers = item.answers.shuffled()

            // Kiíratás betűkkel (A, B, C, D)
            shuffledAnswers.forEachIndexed { i, answer ->
                println("${'A' + i}: $answer")
            }

            print("Your answer: ")
            val input = readLine()?.trim()?.uppercase()

            // Ellenőrzés a véletlenszerű sorrendhez
            val answerIndex = input?.getOrNull(0)?.minus('A') ?: -1
            if (answerIndex in shuffledAnswers.indices && shuffledAnswers[answerIndex] == item.correct) {
                println("✅ Correct!")
                score++
            } else {
                println("❌ Wrong! Correct answer: ${item.correct}")
            }
        }

        println("\nYour final score: $score/${selectedItems.size}")
    }


}
