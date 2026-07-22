package mvvm.jetpack.viewmodel

import mvvm.jetpack.data.Quote

data class QuoteUiState(
    val currentQuote: Quote,
    val favorites: List<Quote> = emptyList()
) {
    val isCurrentFavorite: Boolean
        get() = favorites.any { it.id == currentQuote.id }
}
