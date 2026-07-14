package employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import ch.ivyteam.ivy.environment.Ivy;

public class EmployeeRepository {

  private static EmployeeRepository instance;

  public static EmployeeRepository getInstance() {
    if (instance == null) {
      instance = new EmployeeRepository();
    }
    return instance;
  }

  private EmployeeRepository() {
  }

  public Employee save(Employee employee) {
    if (employee.getId() == null || employee.getId().trim().isEmpty()) {
      employee.setId(UUID.randomUUID().toString());
    }
    if (employee.getCreatedDate() == null) {
      employee.setCreatedDate(LocalDate.now());
    }
    employee.setLastModifiedDate(LocalDate.now());
    if (employee.getStatus() == null) {
      employee.setStatus(EmployeeStatus.ACTIVE);
    }
    Ivy.repo().save(employee);
    return employee;
  }

  public Employee findById(String id) {
    if (id == null || id.trim().isEmpty()) {
      return null;
    }
    List<Employee> all = findAll();
    for (Employee emp : all) {
      if (id.equals(emp.getId())) {
        return emp;
      }
    }
    return null;
  }

  public List<Employee> findAll() {
    return Ivy.repo().search(Employee.class).execute().getAll();
  }

  public List<Employee> findByStatus(EmployeeStatus status) {
    List<Employee> result = new ArrayList<>();
    List<Employee> all = findAll();
    for (Employee emp : all) {
      if (emp.getStatus() == status) {
        result.add(emp);
      }
    }
    return result;
  }

  public void delete(String id) {
    Employee employee = findById(id);
    if (employee != null) {
      Ivy.repo().delete(employee);
    }
  }
}
