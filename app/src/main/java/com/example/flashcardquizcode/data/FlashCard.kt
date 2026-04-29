package com.example.flashcardquizcode.data

data class FlashCard(
    val id: Int,
    val question: String,
    val answer: String
)

object FlashCardRepository {
    private val flashCards = listOf(
        FlashCard(1, "What is the powerhouse of the cell?", "Mitochondria"),
        FlashCard(2, "What is the largest planet in our solar system?", "Jupiter"),
        FlashCard(3, "Who painted the Mona Lisa?", "Leonardo da Vinci"),
        FlashCard(4, "What is the capital of France?", "Paris"),
        FlashCard(5, "What year did World War II end?", "1945")
    )
    
    fun getAllFlashCards(): List<FlashCard> = flashCards
}
