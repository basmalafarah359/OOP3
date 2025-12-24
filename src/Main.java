//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeRepository repo = new EmployeeRepository();

        repo.save(new Employee(1L, "Ahmed"));
        repo.save(new Employee(2L, "Sara"));
        repo.save(new Employee(3L, "Ali"));

        System.out.println("All Employees:");
        for (Employee e : repo.findAll()) {
            System.out.println(e.getId() + " - " + e.getName());
        }

        repo.update(1, new Employee(2L, "Sara Updated"));

        System.out.println("After Update:");
        for (Employee e : repo.findAll()) {
            System.out.println(e.getId() + " - " + e.getName());
        }

        repo.deleteByIndex(0);

        System.out.println("After Delete:");
        for (Employee e : repo.findAll()) {
            System.out.println(e.getId() + " - " + e.getName());
        }

        System.out.println("Find by index 0:");
        Employee emp = repo.findByIndex(0);
        System.out.println(emp.getId() + " - " + emp.getName());
    }
}

