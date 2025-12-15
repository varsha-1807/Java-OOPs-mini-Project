class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void display() {
        System.out.println("Employee: " + name + " ID: " + id);
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e = new Employee("Varsha", 101);
        e.display();
    }
}
