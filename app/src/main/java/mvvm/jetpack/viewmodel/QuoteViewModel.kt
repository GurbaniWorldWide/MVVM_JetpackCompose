package mvvm.jetpack.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import mvvm.jetpack.data.Quote
import mvvm.jetpack.data.QuoteRepository

class QuoteViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        QuoteUiState(currentQuote = QuoteRepository.getRandomQuote())
    )
    val uiState: StateFlow<QuoteUiState> = _uiState.asStateFlow()

    fun nextQuote() {
        _uiState.update { state ->
            state.copy(currentQuote = QuoteRepository.getRandomQuote(exclude = state.currentQuote))
        }
    }

    fun toggleFavorite(quote: Quote) {
        _uiState.update { state ->
            val isAlreadyFavorite = state.favorites.any { it.id == quote.id }
            val updatedFavorites = if (isAlreadyFavorite) {
                state.favorites.filterNot { it.id == quote.id }
            } else {
                state.favorites + quote
            }
            state.copy(favorites = updatedFavorites)
        }
    }
}
