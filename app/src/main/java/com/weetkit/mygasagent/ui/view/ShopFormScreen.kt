package com.weetkit.mygasagent.ui.view

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.weetkit.mygasagent.client.dto.CountyListResponseDto
import com.weetkit.mygasagent.client.dto.ProductListResponseDto
import com.weetkit.mygasagent.client.dto.TownListResponseDto
import com.weetkit.mygasagent.viewmodel.StaticInfoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopFormScreen(viewModel: StaticInfoViewModel, navController: NavController) {
    var shopName by remember { mutableStateOf("") }

    val counties by viewModel.counties.collectAsState()
    val towns by viewModel.towns.collectAsState()
    val products by viewModel.products.collectAsState()


    var selectedCounty: CountyListResponseDto.CountyDto by remember { mutableStateOf(CountyListResponseDto.CountyDto(0, "")) }
    var selectedTown: TownListResponseDto.TownDto by remember { mutableStateOf(TownListResponseDto.TownDto(0, 0, "")) }
    var selectedProducts by remember { mutableStateOf(setOf<ProductListResponseDto.ProductDto>()) }

    // 🔑 Manage dropdown expanded states
    var countyExpanded by remember { mutableStateOf(false) }
    var townExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadCounties()
        viewModel.loadProducts()
    }


    Scaffold(
        topBar = { TopAppBar(title = { Text("Shop Registration") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                Log.d("ShopFormScreen", "Shop: $shopName, State: ${selectedCounty.name}, Town: ${selectedTown.name}, Products: $selectedProducts")
            }) {
                Icon(Icons.Default.Check, contentDescription = "Submit")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            // Shop name
            TextField(
                value = shopName,
                onValueChange = { shopName = it },
                label = { Text("Shop Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // County dropdown
            ExposedDropdownMenuBox(
                expanded = countyExpanded,
                onExpandedChange = { countyExpanded  = !countyExpanded}
            ) {
                TextField(
                    value = selectedCounty.name.ifEmpty { "Select County" },
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("County") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = countyExpanded,
                    onDismissRequest = { countyExpanded = false }
                ) {
                    counties.forEach { county ->
                        DropdownMenuItem(
                            text = { Text(county.name) },
                            onClick = {
                                selectedCounty = county
                                viewModel.loadTowns(county.id)
                                countyExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Town dropdown (enabled only if state is selected)
            ExposedDropdownMenuBox(
                expanded = townExpanded,
                onExpandedChange = { townExpanded = !townExpanded }
            ) {
                TextField(
                    value = selectedTown.name.ifEmpty { "Select Town" },
                    onValueChange = {},
                    readOnly = true,
                    enabled = selectedCounty.name.isNotEmpty(),
                    label = { Text("Town") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                if (selectedCounty.name.isNotEmpty()) {
                    ExposedDropdownMenu(
                        expanded = townExpanded,
                        onDismissRequest = { townExpanded = false}) {
                        towns.forEach { town ->
                            DropdownMenuItem(
                                text = { Text(town.name) },
                                onClick = {
                                    selectedTown = town
                                    townExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Multi-select products
            Text("Select Products:")
//            LazyColumn(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(200.dp)
//            ) {
//                items(products) {
//
//                }
//            }
            products.forEach { product ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedProducts = if (selectedProducts.contains(product)) {
                                selectedProducts - product
                            } else {
                                selectedProducts + product
                            }
                        }
                        .padding(8.dp)
                ) {
                    Checkbox(
                        checked = selectedProducts.contains(product),
                        onCheckedChange = {
                            selectedProducts = if (it) {
                                selectedProducts + product
                            } else {
                                selectedProducts - product
                            }
                        }
                    )
                    Text(product.name)
                }
            }
        }
    }
}

