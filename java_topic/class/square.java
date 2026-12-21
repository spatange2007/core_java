class square {

    int number = 5;

    void calculate() {
        System.out.println("square = " + (number * number));
    }

    public static void main(String[] args) {

        square s1 = new square();

        s1.calculate();
    }
}