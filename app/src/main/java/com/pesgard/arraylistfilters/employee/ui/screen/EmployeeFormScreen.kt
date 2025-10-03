package com.pesgard.arraylistfilters.employee.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.ui.draw.clip
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pesgard.arraylistfilters.employee.data.model.Employee
import com.pesgard.arraylistfilters.ui.components.BackgroundPattern
import com.pesgard.arraylistfilters.ui.theme.gradientBrownEnd
import com.pesgard.arraylistfilters.ui.theme.gradientBrownStart
import com.pesgard.arraylistfilters.ui.theme.textSecondary
import com.pesgard.arraylistfilters.ui.theme.textTertiary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeFormScreen(
    employee: Employee?,
    onSave: (Employee) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(employee?.name ?: "") }
    var position by remember { mutableStateOf(employee?.position ?: "") }
    var age by remember { mutableStateOf(employee?.age?.toString() ?: "") }
    var salary by remember { mutableStateOf(employee?.salary?.toString() ?: "") }

    Box(modifier = Modifier.fillMaxSize()) {
        // Elegant wave pattern background
        BackgroundPattern()

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.92f),
            topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (employee == null) "Agregar Empleado" else "Editar Empleado",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Form card with gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                gradientBrownStart,
                                gradientBrownEnd
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Name field
                    FormTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = "Nombre completo",
                        placeholder = "Ej: Juan Pérez"
                    )

                    // Position field
                    FormTextField(
                        value = position,
                        onValueChange = { position = it },
                        label = "Puesto",
                        placeholder = "Ej: Desarrollador"
                    )

                    // Age field
                    FormTextField(
                        value = age,
                        onValueChange = { if (it.isEmpty() || it.toIntOrNull() != null) age = it },
                        label = "Edad",
                        placeholder = "Ej: 28",
                        keyboardType = KeyboardType.Number
                    )

                    // Salary field
                    FormTextField(
                        value = salary,
                        onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) salary = it },
                        label = "Salario (MXN)",
                        placeholder = "Ej: 50000",
                        keyboardType = KeyboardType.Decimal
                    )
                }
                }

            Spacer(modifier = Modifier.weight(1f))

            // Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f),
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = textSecondary
                    )
                ) {
                    Text("Cancelar", modifier = Modifier.padding(vertical = 4.dp))
                }
                Button(
                    onClick = {
                        if (name.isNotBlank() && position.isNotBlank() &&
                            age.isNotBlank() && salary.isNotBlank()
                        ) {
                            val emp = Employee(
                                id = employee?.id ?: 0,
                                name = name,
                                position = position,
                                salary = salary.toDoubleOrNull() ?: 0.0,
                                age = age.toIntOrNull() ?: 0
                            )
                            onSave(emp)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    shape = MaterialTheme.shapes.small,
                    enabled = name.isNotBlank() && position.isNotBlank() &&
                            age.isNotBlank() && salary.isNotBlank()
                ) {
                    Text(
                        "Guardar",
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
    }
}

@Composable
private fun FormTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = textSecondary,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = textTertiary) },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = textTertiary,
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                cursorColor = MaterialTheme.colorScheme.primary
            ),
            shape = MaterialTheme.shapes.small,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
        )
    }
}