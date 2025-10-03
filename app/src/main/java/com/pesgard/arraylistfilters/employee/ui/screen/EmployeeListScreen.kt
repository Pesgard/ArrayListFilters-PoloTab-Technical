package com.pesgard.arraylistfilters.employee.ui.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pesgard.arraylistfilters.employee.data.model.Employee
import com.pesgard.arraylistfilters.employee.ui.components.EmployeeFilters
import com.pesgard.arraylistfilters.employee.ui.components.EmployeeItemCard
import com.pesgard.arraylistfilters.ui.components.BackgroundPattern
import com.pesgard.arraylistfilters.ui.theme.textSecondary

@Composable
fun EmployeeListScreen(
    employees: List<Employee>,
    onDelete: (Int) -> Unit,
    onEdit: (Employee) -> Unit,
    onAdd: () -> Unit,
    onFilterByName: (String) -> Unit,
    onFilterByPosition: (String) -> Unit,
    onFilterByAgeRange: (Int, Int) -> Unit,
    onFilterBySalaryRange: (Double, Double) -> Unit,
    onResetFilters: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Elegant wave pattern background
        BackgroundPattern()

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.92f),
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAdd,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    shape = CircleShape,
                    elevation = FloatingActionButtonDefaults.elevation(
                        defaultElevation = 8.dp,
                        pressedElevation = 12.dp
                    ),
                    modifier = Modifier.size(64.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Agregar empleado",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "Empleados",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = null,
                        tint = textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "${employees.size} resultados encontrados",
                        style = MaterialTheme.typography.bodyMedium,
                        color = textSecondary
                    )
                }
            }

            // Filters
            EmployeeFilters(
                onFilterByName = onFilterByName,
                onFilterByPosition = onFilterByPosition,
                onFilterByAgeRange = onFilterByAgeRange,
                onFilterBySalaryRange = onFilterBySalaryRange,
                onReset = onResetFilters
            )

            // Employee list
            if (employees.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = null,
                            tint = textSecondary,
                            modifier = Modifier.size(64.dp)
                        )
                        Text(
                            text = "No se encontraron empleados",
                            style = MaterialTheme.typography.titleMedium,
                            color = textSecondary
                        )
                        Text(
                            text = "Intenta ajustar los filtros o agrega un nuevo empleado",
                            style = MaterialTheme.typography.bodyMedium,
                            color = textSecondary.copy(alpha = 0.7f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp)
                        .padding(top = 16.dp, bottom = 80.dp)
                ) {
                    items(employees) { emp ->
                        EmployeeItemCard(emp, onDelete, onEdit)
                    }
                }
            }
        }
        }
    }
}