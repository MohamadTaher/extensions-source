package eu.kanade.tachiyomi.extension.en.asurascans

import keiyoushi.source.model.Comment
import keiyoushi.source.model.SManga
import keiyoushi.utils.escapeMarkdown
import keiyoushi.utils.tryParse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonPrimitive
import kotlin.time.Instant

@Serializable
class CommentDto(
    private val id: JsonPrimitive,
    private val content: String?,
    private val user: UserDto?,
    @SerialName("created_at") private val createdAt: String?,
    private val upvotes: Long?,
    private val downvotes: Long?,
    @SerialName("review_rating") private val reviewRating: Double?,
    @SerialName("reply_count") private val replyCount: Int?,
    private val replies: List<CommentDto>?,
    @SerialName("media_urls") private val mediaUrls: List<String>?,
    @SerialName("gif_url") private val gifUrl: String?,
) {
    @Serializable
    class UserDto(
        val username: String?,
        @SerialName("profile_picture_url") val profilePictureUrl: String?,
    )

    fun toComment(): Comment = Comment(
        id = id.content,
        author = user?.username ?: "Anonymous",
        body = body(),
        avatarUrl = user?.profilePictureUrl?.ifBlank { null },
        postedAt = Instant.tryParse(createdAt),
        likes = upvotes,
        dislikes = downvotes,
        rating = SManga.Rating.of(reviewRating, max = 10)?.score,
        replies = replies.orEmpty().map { it.toComment() },
        replyCount = replyCount ?: 0,
    )

    private fun body(): String {
        val images = (mediaUrls.orEmpty() + listOfNotNull(gifUrl)).distinct().map { "![]($it)" }
        return (listOf(content.orEmpty().escapeMarkdown()) + images).joinToString("\n").trim()
    }
}

@Serializable
class SeriesDto(val series: IdDto)

@Serializable
class IdDto(val id: JsonPrimitive)

@Serializable
class ChapterIdDto(val id: JsonPrimitive, private val number: Float) {
    val numberText get() = number.toString().removeSuffix(".0")
}
