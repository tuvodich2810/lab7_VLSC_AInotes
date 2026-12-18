package vn.edu.vlsc.lab8a

/**
 * Mô hình dữ liệu đại diện cho một tin nhắn trong hội thoại.
 */
data class ChatMessage(
    val id: Long = System.nanoTime(),
    val text: String,
    val isUser: Boolean
)
