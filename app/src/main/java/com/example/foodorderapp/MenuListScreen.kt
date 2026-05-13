package com.example.foodorderapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuListScreen(
    menuItems: List<MenuItem>,
    onItemClick: (MenuItem) -> Unit,
    onIncrease: (Int) -> Unit,
    onDecrease: (Int) -> Unit
) {
    val totalItems = menuItems.sumOf { it.quantity }
    val totalPrice = menuItems.sumOf { it.price * it.quantity }

    Column(modifier = Modifier.fillMaxSize()) {

        // Header
        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Food Order App",
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Menu List
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(menuItems) { item ->
                MenuItemCard(
                    item = item,
                    onClick = { onItemClick(item) },
                    onIncrease = { onIncrease(item.id) },
                    onDecrease = { onDecrease(item.id) }
                )
                HorizontalDivider()
            }
        }

        // Order Summary
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            if (totalItems == 0) {
                Text(
                    text = "No orders yet",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            } else {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Total Items: $totalItems",
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Total Harga: Rp ${"%,d".format(totalPrice)}",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun MenuItemCard(
    item: MenuItem,
    onClick: () -> Unit,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = item.name, fontWeight = FontWeight.Bold)
            Text(text = "Rp ${"%,d".format(item.price)}", color = MaterialTheme.colorScheme.primary)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onDecrease) {
                Text(text = "-", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Text(
                text = "${item.quantity}",
                modifier = Modifier.padding(horizontal = 8.dp),
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = onIncrease) {
                Text(text = "+", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}