import java.util.List;

public class EmpolyeeService {
    private EmployeeRepository repo;

    public void EmployeeService() {
        repo = new EmployeeRepository();
    }

    public void create(Employee employee) {
        repo.save(employee);
    }

    public List<Employee> findAll() {

        return repo.findAll();
    }

    public void deleteByIndex(int index) {

        repo.deleteByIndex(index);
    }

    public void update(int index, Employee employee) {
        repo.update(index, employee);
    }

    public Employee findByIndex(int index) {
        return repo.findByIndex(index);
    }
}








