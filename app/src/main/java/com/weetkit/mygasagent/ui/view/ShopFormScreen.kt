package com.weetkit.mygasagent.ui.view

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.weetkit.mygasagent.client.dto.CountyListResponseDto
import com.weetkit.mygasagent.client.dto.CreateShopRequestDto
import com.weetkit.mygasagent.client.dto.ProductListResponseDto
import com.weetkit.mygasagent.client.dto.TownListResponseDto
import com.weetkit.mygasagent.viewmodel.ShopViewModel
import com.weetkit.mygasagent.viewmodel.StaticInfoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopFormScreen(viewModel: StaticInfoViewModel, shopViewModel: ShopViewModel, navController: NavController) {
    var shopName by remember { mutableStateOf("") }

    val counties by viewModel.counties.collectAsState()
    val towns by viewModel.towns.collectAsState()
    val products by viewModel.products.collectAsState()
    val shopState by shopViewModel.shopState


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
                shopViewModel.createShop(
                    CreateShopRequestDto(
                        name = shopName,
                        townId = selectedTown.id,
                        productIdList = selectedProducts.map { it.id }
                    )
                )
                Log.d("ShopFormScreen", "Shop creation response: $shopState")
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

