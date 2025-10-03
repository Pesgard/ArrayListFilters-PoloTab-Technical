package com.pesgard.arraylistfilters.employee.viewModel

import androidx.lifecycle.ViewModel
import com.pesgard.arraylistfilters.employee.data.model.Employee
import com.pesgard.arraylistfilters.employee.data.repository.EmployeeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

/**
 * EmployeeViewModel
 *
 * ViewModel to manage Employee data and filtering logic.
 *
 * Use EmployeeRepository to fetch initial data.
 * Provides CRUD operations and various filtering methods.
 */

class EmployeeViewModel(
    private val employeeRepository: EmployeeRepository = EmployeeRepository()
) : ViewModel() {

    private val _employees = MutableStateFlow<List<Employee>>(emptyList())
    val employees: StateFlow<List<Employee>> = _employees

    private val _filteredEmployees = MutableStateFlow<List<Employee>>(emptyList())
    val filteredEmployees: StateFlow<List<Employee>> = _filteredEmployees

    init {
        // Load initial data at startup
        val initialList = employeeRepository.getInitialEmployees()
        _employees.value = initialList
        _filteredEmployees.value = initialList
    }

    /**
     * Add a new Employee to ArrayList
     *
     * @param name Employee's name
     * @param position Employee's position
     * @param age Employee's age
     * @param salary Employee's salary
     */
    fun addEmployee(name: String, position: String, age: Int, salary: Double) {
        val newEmployee = Employee(
            id = (_employees.value.maxOfOrNull { it.id } ?: 0) + 1,
            name = name,
            position = position,
            age = age,
            salary = salary
        )
        _employees.update { it + newEmployee }
        _filteredEmployees.value = _employees.value
    }

    /**
     * Update an existing Employee in ArrayList
     *
     * @param updated Employee object with updated details
     *
     */
    fun updateEmployee(updated: Employee) {
        _employees.update { list ->
            list.map { if (it.id == updated.id) updated else it }
        }
        _filteredEmployees.value = _employees.value
    }

    /**
     * Delete an Employee from ArrayList by ID
     *
     * @param employeeId ID of the Employee to delete
     */
    fun deleteEmployee(employeeId: Int) {
        _employees.update { list ->
            list.filterNot { it.id == employeeId }
        }
        _filteredEmployees.value = _employees.value
    }

    // ----------- Filter Functions -----------

    /**
     * Filter Employees by name (case-insensitive, partial match)
     *
     * @param name Name or substring to filter by
     */
    fun filterByName(name: String) {
        _filteredEmployees.value = if (name.isBlank()) {
            _employees.value
        } else {
            _employees.value.filter { it.name.contains(name, ignoreCase = true) }
        }
    }

    /**
     * Filter Employees by position (case-insensitive, exact match)
     *
     * @param position Position to filter by
     */
    fun filterByPosition(position: String) {
        _filteredEmployees.value = if (position.isBlank()) {
            _employees.value
        } else {
            _employees.value.filter { it.position.equals(position, ignoreCase = true) }
        }
    }

    /**
     * Filter Employees by age range
     *
     * @param minAge Minimum age (inclusive)
     * @param maxAge Maximum age (inclusive)
     */
    fun filterByAgeRange(minAge: Int, maxAge: Int) {
        _filteredEmployees.value = _employees.value.filter { it.age in minAge..maxAge }
    }

    /**
     * Filter Employees by salary range
     *
     * @param minSalary Minimum salary (inclusive)
     * @param maxSalary Maximum salary (inclusive)
     */
    fun filterBySalaryRange(minSalary: Double, maxSalary: Double) {
        _filteredEmployees.value = _employees.value.filter { it.salary in minSalary..maxSalary }
    }

    /**
     * Reset all filters to show all Employees
     */
    fun resetFilters() {
        _filteredEmployees.value = _employees.value
    }

    /**
     * Get Employee by ID
     *
     * @param id Employee ID
     * @return Employee if found, null otherwise
     */
    fun getEmployeeById(id: Int): Employee? {
        return _employees.value.find { it.id == id }
    }
}