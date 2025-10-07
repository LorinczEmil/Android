import java.io.File



// Repository for data access
class ItemRepository {
    private val _items = mutableListOf<Item>()
    val items: List<Item> get() = _items

    init {
        loadItemsFromFile("quiz_items.txt")
    }



    private fun loadItemsFromFile(filename: String) {
        try {
            val file = File(filename)
            if (!file.exists()) {
                println("Error: File '$filename' not found. Please create the file with quiz questions.")
                return
            }

            val lines = file.readLines().map { it.trim() }
            var i = 0

            while (i < lines.size) {
                // Skip empty lines
                if (lines[i].isEmpty()) {
                    i++
                    continue
                }

                // Read question (first non-empty line)
                val question = lines[i]
                i++

                // Read 4 answers
                val answers = mutableListOf<String>()
                for (j in 0..3) {
                    if (i < lines.size && lines[i].isNotEmpty() && !lines[i].startsWith("Correct:")) {
                        answers.add(lines[i])
                        i++
                    } else {
                        break
                    }
                }

                // Read correct answer
                var correctIndex = -1
                if (i < lines.size && lines[i].startsWith("Correct:")) {
                    val correctNum = lines[i].substringAfter("Correct:").trim().toIntOrNull()
                    if (correctNum != null && correctNum in 1..4) {
                        correctIndex = correctNum - 1
                    }
                    i++
                }

                // Add item if all data is valid
                if (question.isNotEmpty() && answers.size == 4 && correctIndex != -1) {
                    val correctAnswer = answers[correctIndex]  // ❗ Int -> String
                    _items.add(Item(question, answers, correctAnswer))

                } else {
                    println("Warning: Skipping invalid question format at line $i")
                    // Skip to next empty line or end
                    while (i < lines.size && lines[i].isNotEmpty()) {
                        i++
                    }
                }

                // Skip empty lines between questions
                while (i < lines.size && lines[i].isEmpty()) {
                    i++
                }
            }

            if (_items.isEmpty()) {
                println("Warning: No valid quiz items loaded from file.")
            } else {
                println("Successfully loaded ${_items.size} quiz items from file.")
            }

        } catch (e: Exception) {
            println("Error loading items from file: ${e.message}")
        }
    }

    fun randomItem(): Item {
        return _items.random()
    }

    fun save(item: Item) {
        _items.add(item)
    }

    fun size(): Int {
        return _items.size
    }
}