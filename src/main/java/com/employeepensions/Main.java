package com.employeepensions;

import com.employeepensions.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class Main {

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        EmployeeService service = new EmployeeService();

        System.out.println("=== All Employees ===");
        System.out.println(mapper.writeValueAsString(service.getAllEmployees()));

        System.out.println("\n=== Current Quarterly Enrollees ===");
        System.out.println(mapper.writeValueAsString(service.getCurrentQuarterlyEnrollees()));

        System.out.println("\n=== Next Quarterly Upcoming Enrollees ===");
        System.out.println(mapper.writeValueAsString(service.getNextQuarterlyEnrollees()));
    }
}
