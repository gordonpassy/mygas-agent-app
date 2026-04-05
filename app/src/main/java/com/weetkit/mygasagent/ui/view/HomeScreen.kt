package com.weetkit.mygasagent.ui.view

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.weetkit.mygasagent.client.dto.ProductListResponseDto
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
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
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
                    ProductCard(product)
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: ProductListResponseDto.ProductDto) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Log.d("ProductCard", "Product Image URL: ${product.imageUrl}")

            // Product Image
            AsyncImage(
                model = product.imageUrl, // just pass the URL string directly
                contentDescription = "Profile Picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
//                placeholder = painterResource(R.drawable.placeholder),
//                error = painterResource(R.drawable.error_image)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Product Details
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Capacity: ${product.capacity} ${product.capacityUnit}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Price: ${product.price} ${product.currency}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
