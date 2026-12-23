package keiyoushi.source.model

/**
 * A page of comments, reviews or replies as sources build it.
 *
 * @property nextPage what the app requests the next page with (a page number, an offset or a cursor), `null` on the
 * last page.
 */
class CommentsPage(val comments: List<Comment>, val nextPage: String?)
