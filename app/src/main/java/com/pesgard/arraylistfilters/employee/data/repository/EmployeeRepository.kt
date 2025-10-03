package com.pesgard.arraylistfilters.employee.data.repository

import com.pesgard.arraylistfilters.employee.data.model.Employee

/**
 * EmployeeRepository
 *
 * Repository class that provides initial sample data for Employee entities.
 * In a production app, this would fetch data from a database or API.
 */
class EmployeeRepository {

    /**
     * Provides a list of initial employees with diverse data for testing filters
     */
    fun getInitialEmployees(): List<Employee> = listOf(
        Employee(1, "Ana García Martínez", 28, "Desarrollador", 45000.0),
        Employee(2, "Carlos Rodríguez López", 32, "Gerente", 85000.0),
        Employee(3, "María Fernández Silva", 25, "Diseñador", 40000.0),
        Employee(4, "José Luis Hernández", 35, "Desarrollador", 55000.0),
        Employee(5, "Laura Martínez Ruiz", 29, "QA Tester", 38000.0),
        Employee(6, "Roberto Sánchez Díaz", 42, "Gerente", 95000.0),
        Employee(7, "Patricia González Cruz", 31, "Analista", 48000.0),
        Employee(8, "Miguel Ángel Torres", 27, "Desarrollador", 42000.0),
        Employee(9, "Carmen López Morales", 38, "Diseñador", 52000.0),
        Employee(10, "Francisco Ramírez", 33, "Analista", 50000.0),
        Employee(11, "Isabel Castro Vargas", 26, "QA Tester", 36000.0),
        Employee(12, "Antonio Moreno Vega", 45, "Gerente", 110000.0),
        Employee(13, "Sofía Jiménez Ortiz", 24, "Desarrollador", 38000.0),
        Employee(14, "Diego Álvarez Ramos", 30, "Diseñador", 46000.0),
        Employee(15, "Elena Romero Flores", 34, "Analista", 54000.0)
    )
}