import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    int age;
    double grade;

    Student(String name, int age, double grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    @Override
    public String toString(){
        return name + " " + age + " " + grade;
    }
}


 class main2 {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Alice", 20, 85),
            new Student("Bob", 19, 70),
            new Student("Charlie", 21, 90)
        );

        List<Student> filteredSorted = students.stream()
            .filter(s -> s.grade > 75)           // filter grade > 75
            .sorted((s1, s2) -> s1.name.compareTo(s2.name))  // sort by name
            .collect(Collectors.toList());

        System.out.println("Filtered and Sorted Students:");
        filteredSorted.forEach(System.out::println);
    }
}
