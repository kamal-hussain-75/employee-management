package employee_management.repositry;


import org.springframework.data.jpa.repository.JpaRepository;

import employee_management.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}