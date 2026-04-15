package com.fullstack.controller;


import com.fullstack.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/employees")
@Slf4j
public class EmployeeController {

    List<Employee> employeeList = Stream.of(new Employee(121L, "SWARA", 990000.99),
            new Employee(111L, "NEHA", 950000.99),
            new Employee(191L, "SHUBHAM", 690000.99),
            new Employee(151L, "RIYA", 920000.99),
            new Employee(11L, "RISHABH", 970000.99)).collect(Collectors.toList());

    @GetMapping("/findall")
    public ResponseEntity<List<Employee>> findAll() {

        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }

    @GetMapping("/findbyname")
    public ResponseEntity<List<Employee>> findByName(@RequestParam(defaultValue = "SWARA") String empName) {

        return new ResponseEntity<>(employeeList.stream().filter(emp -> emp.getEmpName().equals(empName)).toList(), HttpStatus.OK);
    }

    @GetMapping("/sortbyname")
    public ResponseEntity<List<Employee>> sortByName() {

        return new ResponseEntity<>(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpName)).toList(), HttpStatus.OK);
    }
    @GetMapping("/sortbysalary")
    public ResponseEntity<List<Employee>> sortBySalary() {

        return new ResponseEntity<>(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpSalary).reversed()).toList(), HttpStatus.OK);
    }

    @GetMapping("/loaneligible/{empId}")
    public ResponseEntity<String> loanEligiblity(@PathVariable long empId) {
        String msg = "";
        boolean flag=false;

        for(Employee emp:employeeList){
            if(emp.getEmpId()==empId && emp.getEmpSalary()>=95000.00){
                msg= "Eligible for Loan ";
                flag = true;
            }
        }

        if(!flag){
            msg= "Not Eligible for Loan ";
        }
        return new ResponseEntity<>(msg,HttpStatus.OK);

    }


}


