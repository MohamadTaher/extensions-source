package eu.kanade.tachiyomi.source.model

/**
 * Page of comments, reviews or replies.
 *
 * Not in tachiyomix; only apps that show comments have it.
 *
 * @property nextPage What to request the next page with, `null` on the last one.
 */
@Suppress("Unused")
class CommentsPage(val comments: List<Comment>, val nextPage: String?)
