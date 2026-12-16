class inverted_triangle_pattern_of_number {
    public static void main(String[] args) {
        for(int i=5; i>=1; i--) {
            for(int a=1; a<=i; a++) {
                System.out.print( a + " ");
            }
            System.out.println();
        }
    }
}
/*

1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1 

*/