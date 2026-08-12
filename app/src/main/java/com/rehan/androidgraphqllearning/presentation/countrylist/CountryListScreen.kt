package com.rehan.androidgraphqllearning.presentation.countrylist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rehan.androidgraphqllearning.domain.model.Country

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryListScreen(
    continentName: String,
    onBackClick: () -> Unit,
    viewModel: CountryListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(continentName) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

                uiState.error != null -> Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Error: ${uiState.error}")
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { viewModel.loadCountries() }) {
                        Text("Retry")
                    }
                }

                else -> LazyColumn {
                    items(uiState.countries) { country: Country ->
                        ListItem(
                            headlineContent = { Text("${country.emoji}  ${country.name}") },
                            supportingContent = country.capital?.let { { Text("Capital: $it") } }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}