package mvvm.jetpack.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import mvvm.jetpack.ui.screens.FavoritesScreen
import mvvm.jetpack.ui.screens.QuoteScreen
import mvvm.jetpack.viewmodel.QuoteViewModel

private enum class AppTab(val label: String) {
    QUOTE("Quote"),
    FAVORITES("Favorites")
}

@Composable
fun QuotesApp(viewModel: QuoteViewModel = viewModel()) {
    var selectedTab by remember { mutableStateOf(AppTab.QUOTE) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == AppTab.QUOTE,
                    onClick = { selectedTab = AppTab.QUOTE },
                    icon = { Icon(Icons.Filled.Home, contentDescription = AppTab.QUOTE.label) },
                    label = { Text(AppTab.QUOTE.label) }
                )
                NavigationBarItem(
                    selected = selectedTab == AppTab.FAVORITES,
                    onClick = { selectedTab = AppTab.FAVORITES },
                    icon = { Icon(Icons.Filled.Favorite, contentDescription = AppTab.FAVORITES.label) },
                    label = { Text(AppTab.FAVORITES.label) }
                )
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            AppTab.QUOTE -> QuoteScreen(
                quote = uiState.currentQuote,
                isFavorite = uiState.isCurrentFavorite,
                onNextQuote = viewModel::nextQuote,
                onToggleFavorite = { viewModel.toggleFavorite(uiState.currentQuote) },
                modifier = Modifier.padding(innerPadding)
            )
            AppTab.FAVORITES -> FavoritesScreen(
                favorites = uiState.favorites,
                onToggleFavorite = viewModel::toggleFavorite,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
