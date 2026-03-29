package com.weetkit.mygasagent.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.weetkit.mygasagent.client.dto.ShopListResponseDto
import com.weetkit.mygasagent.ui.Screens
import com.weetkit.mygasagent.ui.theme.NavigationBarMediumTheme
import com.weetkit.mygasagent.viewmodel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: ShopViewModel,
    navController: NavController
) {
    val shops by viewModel.shops.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadShops()
    }

    NavigationBarMediumTheme {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        navController.navigate(Screens.ShopForm.route)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Item"
                    )
                }
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.Top
                ) {
                    shops.forEach { shop ->
                        ShopSummaryCard(shop)
                    }
                }
            }
        }
    }
}

@Composable
fun ShopSummaryCard(shop: ShopListResponseDto.ShopDto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Shop Summary",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Shop Name: ${shop.name}")
            Text(text = "Town: ${shop.town.name}")
            Text(text = "County ID: ${shop.town.countyId}")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Products:",
                style = MaterialTheme.typography.titleSmall
            )
            if (shop.products.isEmpty()) {
                Text(text = "No products available")
            } else {
                shop.products.forEach { product ->
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(text = "- ${product.name}")
                        Text(text = "Capacity: ${product.capacity} ${product.capacityUnit}")
                        Text(text = "Price: ${product.price} ${product.currency}")
                    }
                }
            }
        }
    }
}

