package employee_management.service;



import java.util.List;

import employee_management.model.Employee;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
}
