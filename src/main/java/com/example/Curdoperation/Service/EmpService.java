package com.example.Curdoperation.Service;

import com.example.Curdoperation.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class EmpService {
    List<Employee> employeeList = new ArrayList<>(Arrays.asList(
            new Employee("EmpTEST001","lan@moon"),
            new Employee("EmpDev002","lan@Earth"),
            new Employee("EmpBus001","hhhdhdh@djdj")
    )
    );

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public Employee getOneEmployee(int id) {
        return employeeList.get(id);
    }

    public void addempo(Employee employee) {
      employeeList.add(employee);
    }

    public void updateNew( Employee employee, int i) {

        employeeList.add(i,employee);
    }

    public void deleteEmployee(int indexNO) {
       employeeList.remove(indexNO);
    }
}
