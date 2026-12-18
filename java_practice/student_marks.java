class student_marks {
    public static void main(String[] args) {

        String name = "vaibhav";

        int maths = 80;
        int english = 90;
        int science = 70;

        int total = maths + english + science;
        int percentage = total / 3;

        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}