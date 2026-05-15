package com.example.nammaskill.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Quick Access")
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FeatureButton("Courses", Modifier.weight(1f))
            FeatureButton("Nearby Centers", Modifier.weight(1f))
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Success Stories")
        SuccessStoriesSection()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Upcoming Batches")
        UpcomingBatchesSection()
    }
}

@Composable
fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(24.dp)
    ) {
        Text(
            "Namma-Skill",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Your bridge to a brighter future through skill development.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun FeatureButton(label: String, modifier: Modifier = Modifier) {
    ElevatedButton(
        onClick = { /* Handle click */ },
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(label)
    }
}

@Composable
fun SuccessStoriesSection() {
    val stories = listOf(
        "Ravi found a job as an Electrician in Bagalkot.",
        "Meena started her own boutique after the Sewing course.",
        "Kiran is now working as a Mobile Technician."
    )
    
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(stories) { story ->
            Card(
                modifier = Modifier
                    .width(200.dp)
                    .height(100.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Box(modifier = Modifier.padding(16.dp).fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(story, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
            }
        }
    }
}

@Composable
fun UpcomingBatchesSection() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        BatchItem("Welding", "Starts: Oct 15", "Bagalkot Center")
        BatchItem("Coding", "Starts: Oct 20", "District Skill Center")
    }
}

@Composable
fun BatchItem(trade: String, date: String, center: String) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(trade, fontWeight = FontWeight.Bold)
                Text(center, style = MaterialTheme.typography.bodySmall)
            }
            Text(date, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
        }
    }
}
