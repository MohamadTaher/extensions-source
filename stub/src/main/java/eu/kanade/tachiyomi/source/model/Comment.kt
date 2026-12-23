package eu.kanade.tachiyomi.source.model

/**
 * Comment, review or reply on the source.
 *
 * Not in tachiyomix; only apps that show comments have it.
 *
 * @property id Id of the comment on the source.
 * @property author Name of the author.
 * @property body Content in Markdown.
 * @property avatarUrl Absolute URL of the author's picture, `null` if there is none.
 * @property postedAt Unix epoch time in milliseconds, `0` if unknown.
 * @property likes Number of likes, `null` if the source does not provide it.
 * @property dislikes Number of dislikes, `null` if the source does not provide it.
 * @property rating Score a review gives the manga, between 0 and 100, `null` if it gives none.
 * @property replies Replies the source sends along with the comment, which can have replies of their own.
 * @property replyCount Number of replies, including those not in [replies].
 */
@Suppress("Unused")
class Comment(
    val id: String,
    val author: String,
    val body: String,
    val avatarUrl: String? = null,
    val postedAt: Long = 0,
    val likes: Long? = null,
    val dislikes: Long? = null,
    val rating: Int? = null,
    val replies: List<Comment> = emptyList(),
    val replyCount: Int = replies.size,
)
