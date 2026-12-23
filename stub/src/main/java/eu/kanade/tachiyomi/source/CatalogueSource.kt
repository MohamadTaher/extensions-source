package eu.kanade.tachiyomi.source

import eu.kanade.tachiyomi.source.model.CommentsPage
import eu.kanade.tachiyomi.source.model.SChapter
import eu.kanade.tachiyomi.source.model.SManga

@Suppress("Unused")
interface CatalogueSource : Source {

    /**
     * An ISO 639-1 compliant language code (two letters in lower case).
     */
    val lang: String

    /**
     * Whether parsing related mangas in manga page or extension provide custom related mangas request.
     * Only Supported on Komikku
     * @default false
     */
    val supportsRelatedMangas: Boolean get() = false

    /**
     * Extensions doesn't want to use App's [getRelatedMangaListBySearch].
     * Only Supported on Komikku
     * @default false
     */
    val disableRelatedMangasBySearch: Boolean get() = false

    /**
     * Disable showing any related titles.
     * Only Supported on Komikku
     * @default false
     */
    val disableRelatedMangas: Boolean get() = false

    /**
     * Fetch related mangas for a manga from source/site.
     * Only Supported on Komikku
     *
     * @param manga the current manga to get related mangas.
     * @return the related mangas for the current manga.
     * @throws UnsupportedOperationException if a source doesn't support related mangas.
     */
    suspend fun fetchRelatedMangaList(manga: SManga): List<SManga> = throw UnsupportedOperationException("Unsupported!")

    /**
     * Whether the source provides comments.
     * Only supported on apps that show comments
     * @default false
     */
    val supportsComments: Boolean get() = false

    /**
     * Whether the source provides reviews of mangas.
     * Only supported on apps that show comments
     * @default false
     */
    val supportsReviews: Boolean get() = false

    /**
     * Fetch a page of comments.
     * Only supported on apps that show comments
     *
     * @param manga the manga to get comments of.
     * @param chapter the chapter to get comments of, or null for those on the manga itself.
     * @param page the previous page's [CommentsPage.nextPage], or null for the first page.
     * @throws UnsupportedOperationException if a source doesn't support comments.
     */
    suspend fun fetchCommentList(manga: SManga, chapter: SChapter?, page: String?): CommentsPage = throw UnsupportedOperationException("Unsupported!")

    /**
     * Fetch a page of reviews.
     * Only supported on apps that show comments
     *
     * @param manga the manga to get reviews of.
     * @param page the previous page's [CommentsPage.nextPage], or null for the first page.
     * @throws UnsupportedOperationException if a source doesn't support reviews.
     */
    suspend fun fetchReviewList(manga: SManga, page: String?): CommentsPage = throw UnsupportedOperationException("Unsupported!")

    /**
     * Fetch a page of replies to a comment, a review or another reply.
     * Only supported on apps that show comments
     *
     * @param manga the manga the comment is on.
     * @param chapter the chapter the comment is on, or null if it is on the manga itself.
     * @param commentId the id of the comment to get replies to.
     * @param page the previous page's [CommentsPage.nextPage], or null for the first page.
     * @throws UnsupportedOperationException if a source doesn't support comments.
     */
    suspend fun fetchReplyList(manga: SManga, chapter: SChapter?, commentId: String, page: String?): CommentsPage = throw UnsupportedOperationException("Unsupported!")
}
