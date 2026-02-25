package employee_management.service;



import java.util.List;
import org.springframework.stereotype.Service;

import employee_management.model.Employee;
import employee_management.repositry.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee saveEmployee(Employee employee){
        return repo.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return repo.findAll();
    }
}
