package com.rehan.androidgraphqllearning.presentation.continentlist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rehan.androidgraphqllearning.domain.model.Continent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContinentListScreen(
    onContinentClick: (code: String, name: String) -> Unit,
    viewModel: ContinentListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Continents") }) }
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
                    Button(onClick = { viewModel.loadContinents() }) {
                        Text("Retry")
                    }
                }

                else -> LazyColumn {
                    items(uiState.continents) { continent: Continent ->
                        ListItem(
                            headlineContent = { Text(continent.name) },
                            modifier = Modifier.clickable {
                                onContinentClick(continent.code, continent.name)
                            }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}