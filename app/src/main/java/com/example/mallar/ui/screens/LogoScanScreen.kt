package com.example.mallar.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mallar.R
import com.example.mallar.ui.theme.*

@Composable
fun LogoScanScreen(
    onBackClick: () -> Unit,
    onStoreSelected: () -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CameraPlaceholder)
    ) {
        // --- Full Screen Camera Background Placeholder ---
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().alpha(0.6f)
        )

        // --- Top Navigation / Back Button ---
        AnimatedVisibility(
            visible = !isExpanded,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Surface(
                onClick = onBackClick,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(16.dp)
                    .size(56.dp),
                shape = CircleShape,
                color = White
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Teal,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        // --- Expanded Store List ---
        AnimatedVisibility(
            visible = isExpanded,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(top = 100.dp) // Adjusted to not cover search bar
                    .background(
                        color = Color.White.copy(alpha = 0.95f),
                        shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                    )
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    contentPadding = PaddingValues(bottom = 140.dp)
                ) {
                    items(sampleStoreList) { store ->
                        StoreResultItem(store, onClick = onStoreSelected)
                    }
                }
            }
        }

        // --- Dynamic Search Bar (The "Hero" Element) ---
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = if (isExpanded) 16.dp else 0.dp, bottom = if (isExpanded) 0.dp else 48.dp)
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = if (isExpanded) Alignment.TopCenter else Alignment.BottomCenter
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // Search Container
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(72.dp)
                        .shadow(12.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp),
                    color = White
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Text Input Area
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(16.dp))
                                .border(1.dp, Color(0xFFC7B8F5), RoundedCornerShape(16.dp))
                                .clickable { isExpanded = true }
                                .padding(horizontal = 16.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (searchQuery.isEmpty() && !isExpanded) {
                                Text("Where to go...", color = TextSecondary.copy(alpha = 0.6f))
                            } else {
                                BasicTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    textStyle = LocalTextStyle.current.copy(fontSize = 16.sp, color = TextPrimary),
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true
                                )
                            }
                        }

                        if (!isExpanded) {
                            Spacer(modifier = Modifier.width(8.dp))
                            // Search Button
                            Button(
                                onClick = { isExpanded = true },
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(110.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Teal)
                            ) {
                                Text("Search", fontWeight = FontWeight.Bold)
                            }
                        } else {
                            IconButton(onClick = { 
                                isExpanded = false 
                                searchQuery = ""
                            }) {
                                Icon(Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                            }
                        }
                    }
                }

                if (!isExpanded) {
                    Spacer(modifier = Modifier.width(12.dp))
                    // Filter Icon
                    Surface(
                        modifier = Modifier.size(56.dp),
                        shape = CircleShape,
                        color = White,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Teal.copy(alpha = 0.2f))
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Tune, contentDescription = "Filter", tint = Teal)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StoreResultItem(store: StoreSearchItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Circular Logo
        Surface(
            modifier = Modifier.size(80.dp),
            shape = CircleShape,
            color = SurfaceLight,
            shadowElevation = 2.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(store.initials, fontWeight = FontWeight.ExtraBold, color = store.themeColor, fontSize = 20.sp)
            }
        }

        Spacer(modifier = Modifier.width(20.dp))

        Column {
            Text(
                text = store.name,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, null, tint = RedAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(store.distance, color = TextSecondary, fontSize = 15.sp)
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Icon(Icons.Default.AccessTime, null, tint = RedAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(store.time, color = TextSecondary, fontSize = 15.sp)
            }
        }
    }
}

private data class StoreSearchItem(
    val name: String,
    val initials: String,
    val distance: String,
    val time: String,
    val themeColor: Color
)

private val sampleStoreList = listOf(
    StoreSearchItem("H&M", "HM", "230m", "5min", Color(0xFFE50010)),
    StoreSearchItem("HP", "HP", "240m", "5min", Color(0xFF0096D6)),
    StoreSearchItem("HomeCentre", "HC", "250m", "6min", Color(0xFFD4A34F)),
    StoreSearchItem("Hollister", "HO", "290m", "8min", Color(0xFF1C3A5F)),
    StoreSearchItem("Hugo Boss", "HB", "293m", "8min", Color(0xFF1A1A1A))
)
