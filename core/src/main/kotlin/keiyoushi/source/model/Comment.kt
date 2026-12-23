package keiyoushi.source.model

/**
 * A comment, review or reply as sources build it.
 *
 * @property id the comment's id on the site, what [keiyoushi.source.KeiSource.getReplyList] is called with.
 * @property body the content in Markdown, like [SManga.description]; pass plain text through `escapeMarkdown`.
 * @property avatarUrl absolute URL of the author's picture.
 * @property postedAt epoch time in milliseconds, `0` when the site doesn't give one.
 * @property likes `null` when the site doesn't count them.
 * @property dislikes `null` when the site doesn't count them.
 * @property rating the score a review gives the manga, from 0 to 100 like [SManga.Rating.score].
 * @property replies the replies the site sends along with the comment, which can have replies of their own.
 * @property replyCount how many replies there are, including those not in [replies].
 */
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
