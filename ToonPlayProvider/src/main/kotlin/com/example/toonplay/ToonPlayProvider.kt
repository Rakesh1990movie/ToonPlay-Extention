package com.example.toonplay

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType

/**
 * Safe starter only:
 * - Does not scrape a third-party streaming site.
 * - Does not extract video/server/download URLs.
 * - Connect search() only to an API or catalogue that the site owner
 *   is authorized to make available to this extension.
 */
class ToonPlayProvider : MainAPI() {
    override var mainUrl = "https://example.org/"
    override var name = "ToonPlay (Starter)"
    override var lang = "en"
    override val hasMainPage = false

    override val supportedTypes = setOf(
        TvType.Anime,
        TvType.TvSeries,
        TvType.Movie
    )

    override suspend fun search(query: String): List<SearchResponse> {
        // TODO: Replace with the website owner's documented,
        // authorized catalogue/search API.
        // Return an empty list until that API is supplied.
        return emptyList()
    }
}
