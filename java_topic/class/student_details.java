class Student {
    String name = "Shravani";
    int rollNo = 192;
    double marks = 7.11;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}