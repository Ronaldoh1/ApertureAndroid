package com.sunflow.reignited.aperture.core.bookmarks

data class Bookmark(val id: String, val title: String, val type: String, val moduleId: String, val timestamp: Long = System.currentTimeMillis())

object BookmarkManager {
    private val bookmarks = mutableListOf<Bookmark>()
    fun add(bookmark: Bookmark) { bookmarks.add(bookmark) }
    fun remove(id: String) { bookmarks.removeAll { it.id == id } }
    fun getAll(): List<Bookmark> = bookmarks.toList()
    fun isBookmarked(id: String): Boolean = bookmarks.any { it.id == id }
}
