package com.pesgard.arraylistfilters.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.pesgard.arraylistfilters.employee.ui.screen.EmployeeDashboardScreen
import com.pesgard.arraylistfilters.employee.ui.screen.EmployeeFormScreen
import com.pesgard.arraylistfilters.employee.ui.screen.EmployeeListScreen
import com.pesgard.arraylistfilters.employee.viewModel.EmployeeViewModel

@Composable
fun EmployeeNavHost(navController: NavHostController, viewModel: EmployeeViewModel) {
    val employees by viewModel.employees.collectAsState()
    val filteredEmployees by viewModel.filteredEmployees.collectAsState()

    NavHost(navController = navController, startDestination = "list") {

        composable("dashboard") {
            EmployeeDashboardScreen(
                totalEmployees = employees.size,
                averageAge = employees.map { it.age }.average(),
                averageSalary = employees.map { it.salary }.average(),
                onNavigateToList = { navController.navigate("list") }
            )
        }

        composable("list") {
            EmployeeListScreen(
                employees = filteredEmployees,
                onDelete = { id -> viewModel.deleteEmployee(id) },
                onEdit = { emp -> navController.navigate("form/${emp.id}") },
                onAdd = { navController.navigate("form/-1") },
                onFilterByName = { name -> viewModel.filterByName(name) },
                onFilterByPosition = { position -> viewModel.filterByPosition(position) },
                onFilterByAgeRange = { minAge, maxAge -> viewModel.filterByAgeRange(minAge, maxAge) },
                onFilterBySalaryRange = { minSalary, maxSalary -> viewModel.filterBySalaryRange(minSalary, maxSalary) },
                onResetFilters = { viewModel.resetFilters() }
            )
        }

        composable("form/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: -1
            EmployeeFormScreen(
                employee = if (id > 0) viewModel.getEmployeeById(id) else null,
                onSave = { emp ->
                    if (id == -1) {
                        viewModel.addEmployee(emp.name, emp.position, emp.age, emp.salary)
                    } else {
                        viewModel.updateEmployee(emp)
                    }
                    navController.popBackStack()
                },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}