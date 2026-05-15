package com.example.nammaskill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.nammaskill.data.CourseRepository
import com.example.nammaskill.model.Course
import com.example.nammaskill.genai.GenAIHelper

@Composable
fun CourseFinderScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedDuration by remember { mutableStateOf("All") }
    
    val courses = CourseRepository.courses.filter {
        (selectedDuration == "All" || it.duration.contains(selectedDuration)) &&
        (it.title.contains(searchQuery, ignoreCase = true) || it.trade.contains(searchQuery, ignoreCase = true))
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Course Finder", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search by trade (e.g. Coding, Welding)") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = selectedDuration == "All",
                onClick = { selectedDuration = "All" },
                label = { Text("All") }
            )
            FilterChip(
                selected = selectedDuration == "Short Term",
                onClick = { selectedDuration = "Short Term" },
                label = { Text("Short Term") }
            )
            FilterChip(
                selected = selectedDuration == "Long Term",
                onClick = { selectedDuration = "Long Term" },
                label = { Text("Long Term") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("${courses.size} courses found", style = MaterialTheme.typography.bodySmall)

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(courses) { course ->
                CourseCard(course)
            }
        }
    }
}

@Composable
fun CourseCard(course: Course) {
    var showSummary by remember { mutableStateOf(false) }
    var summary by remember { mutableStateOf("") }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(course.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(course.trade, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
                if (course.jobGuarantee) {
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Job Guaranteed", style = MaterialTheme.typography.labelSmall) },
                        icon = { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            
            HorizontalDivider(thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
            
            Spacer(modifier = Modifier.height(8.dp))

            InfoRow("Duration", course.duration)
            InfoRow("Center", course.center)
            InfoRow("Eligibility", course.eligibility)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    summary = GenAIHelper.generateCandidateSummary(
                        name = "Ravi Kumar",
                        education = "PUC",
                        interest = course.trade,
                        course = course
                    )
                    showSummary = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Apply & Generate Summary")
            }

            if (showSummary) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Application Preview:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge)
                        Text(summary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 2.dp)) {
        Text("$label: ", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
