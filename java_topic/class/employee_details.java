class Employee {
    String name = "vaibhav";
    int id =101;
    double salary = 25000;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();
        e.display();
    }
}