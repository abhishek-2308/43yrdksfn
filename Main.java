import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString(){
        return id + " " + name + " " + salary;
    }
}

class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice", 50000));
        employees.add(new Employee(102, "Bob", 45000));
        employees.add(new Employee(103, "Charlie", 55000));

        // Sort by salary
        employees.sort(Comparator.comparingDouble(e -> e.salary));
        System.out.println("Employees sorted by salary:");
        employees.forEach(System.out::println);

        // Sort by name
        employees.sort(Comparator.comparing(e -> e.name));
        System.out.println("\nEmployees sorted by name:");
        employees.forEach(System.out::println);
    }
}
