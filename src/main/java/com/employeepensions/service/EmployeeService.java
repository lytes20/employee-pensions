package com.employeepensions.service;

import com.employeepensions.model.Employee;
import com.employeepensions.model.PensionPlan;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeService {

    private final List<Employee> employees;

    public EmployeeService() {
        employees = new ArrayList<>();

        employees.add(new Employee(1, "Daniel", "Agar",
                LocalDate.of(2025, 8, 17), 105945.50, null));

        employees.add(new Employee(2, "Benard", "Shaw",
                LocalDate.of(2025, 2, 3), 197750.00,
                new PensionPlan("EX0089", LocalDate.of(2026, 2, 3), 450.00)));

        employees.add(new Employee(3, "Carly", "Jones",
                LocalDate.of(2024, 5, 16), 842000.75,
                new PensionPlan("SM2307", LocalDate.of(2025, 5, 17), 1555.50)));

        employees.add(new Employee(4, "Wesley", "Schneider",
                LocalDate.of(2025, 4, 30), 174500.00, null));

        employees.add(new Employee(5, "Anna", "Wiltord",
                LocalDate.of(2025, 9, 15), 185750.00, null));

        employees.add(new Employee(6, "Yosef", "Tesfalem",
                LocalDate.of(2025, 7, 31), 100000.00, null));

        employees.add(new Employee(7, "Johnny", "Edwards",
                LocalDate.of(2025, 7, 9), 95500.00, null));
    }

    public List<Employee> getAllEmployees() {
        List<Employee> result = new ArrayList<>(employees);
        result.sort(Comparator.comparingDouble(Employee::getYearlySalary).reversed()
                .thenComparing(Employee::getLastName));
        return result;
    }

    public List<Employee> getCurrentQuarterlyEnrollees() {
        LocalDate today = LocalDate.now();
        LocalDate[] bounds = getQuarterBounds(today);
        return getEnrollees(bounds[0], bounds[1],
                Comparator.comparing(Employee::getEmploymentDate).reversed());
    }

    public List<Employee> getNextQuarterlyEnrollees() {
        LocalDate today = LocalDate.now();
        LocalDate[] bounds = getQuarterBounds(today);
        LocalDate nextStart = bounds[1].plusDays(1);
        LocalDate[] nextBounds = getQuarterBounds(nextStart);
        return getEnrollees(nextBounds[0], nextBounds[1],
                Comparator.comparing(Employee::getEmploymentDate).reversed()
                        .thenComparingDouble(Employee::getYearlySalary));
    }

    private List<Employee> getEnrollees(LocalDate quarterStart, LocalDate quarterEnd,
                                        Comparator<Employee> order) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getPensionPlan() != null) continue;
            if (e.getYearlySalary() < 100_000.00) continue;
            LocalDate anniversary = e.getEmploymentDate().plusYears(1);
            if (!anniversary.isBefore(quarterStart) && !anniversary.isAfter(quarterEnd)) {
                result.add(e);
            }
        }
        result.sort(order);
        return result;
    }

    private LocalDate[] getQuarterBounds(LocalDate date) {
        int month = date.getMonthValue();
        int quarterStartMonth = ((month - 1) / 3) * 3 + 1;
        LocalDate start = LocalDate.of(date.getYear(), quarterStartMonth, 1);
        LocalDate end = start.plusMonths(3).minusDays(1);
        return new LocalDate[]{start, end};
    }
}
