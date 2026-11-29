package com.insistor.search

sealed interface SearchEvent {
    data class Search(val query: String) : SearchEvent
}
