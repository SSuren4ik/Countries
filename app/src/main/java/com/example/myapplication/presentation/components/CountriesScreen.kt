package com.example.myapplication.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapplication.presentation.CountriesEvent
import com.example.myapplication.presentation.CountriesUiState

@Composable
fun CountriesScreen(
    uiState: CountriesUiState,
    onEvent: (CountriesEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is CountriesUiState.Loading -> LoadingState(modifier)
        is CountriesUiState.Success -> CountriesList(
            countries = uiState.countries,
            onCountryClick = { country ->
                onEvent(CountriesEvent.OnCountryClick(country))
            },
            modifier = modifier
        )
        is CountriesUiState.Error -> ErrorState(
            message = uiState.message,
            onRetry = { onEvent(CountriesEvent.OnRetryClick) },
            modifier = modifier
        )
    }
}
