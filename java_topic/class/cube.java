class cube {

    int number = 5;

    void calculate() {
        System.out.println("Cube = " + (number * number * number));
    }

    public static void main(String[] args) {

        cube c1 = new cube();

        c1.calculate();
    }
}