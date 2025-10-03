package com.pesgard.arraylistfilters

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.pesgard.arraylistfilters.employee.viewModel.EmployeeViewModel
import com.pesgard.arraylistfilters.nav.EmployeeNavHost
import com.pesgard.arraylistfilters.ui.theme.ArrayListFiltersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArrayListFiltersTheme {
                val navController = rememberNavController()
                val viewModel: EmployeeViewModel = viewModel()
                EmployeeNavHost(navController, viewModel)
            }
        }
    }
}