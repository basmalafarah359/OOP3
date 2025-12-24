import java.util.ArrayList;
import java.util.List;

import static java.util.Collections.emptyList;

public class EmployeeRepository {

    List<Employee> employeeList = new ArrayList<>();


    public void save(Employee employee) {
        employeeList.add(employee);
    }

    public void deleteByIndex(int index) {
        employeeList.remove(index);

    }

    public  List<Employee> findAll() {


        return emptyList();
    }

    public Employee update(int index, Employee employee) {
        employeeList.set(index, employee);
        return employee;
    }


    public Employee findByIndex(int index) {
    return employeeList.get(index);
    }
}
