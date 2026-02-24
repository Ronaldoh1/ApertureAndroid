package com.sunflow.reignited.aperture.core.search

data class SearchResult(val id: String, val title: String, val type: String, val moduleId: String)

object SearchManager {
    fun search(query: String): List<SearchResult> {
        if (query.isBlank()) return emptyList()
        // TODO: Full implementation
        return emptyList()
    }
}
