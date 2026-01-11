package io.github.andersonfds.breakingnews.ui.navigation

import android.net.Uri
import io.github.andersonfds.breakingnews.domain.model.Headline

object Route {
    const val HEADLINES = "headlines"
    const val ARTICLE = "article?url={url}&title={title}&coverUrl={coverUrl}"

    fun article(headline: Headline) : String {
        val encodedTitle = Uri.encode(headline.title)
        val encodedCoverUrl = Uri.encode(headline.coverUrl ?: "")
        return "article?url=${headline.url}&title=$encodedTitle&coverUrl=$encodedCoverUrl"
    }
}