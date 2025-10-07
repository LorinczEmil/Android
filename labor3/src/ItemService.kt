class ItemService(private val itemRepository: ItemRepository) {

    fun selectRandomItems(count: Int): List<Item> {
        val items = itemRepository.items.shuffled()
        return if (count >= items.size) items else items.take(count)
    }

    // új funkció: minden kérdés random sorrendben
    fun selectAllRandom(): List<Item> = itemRepository.items.shuffled()
}