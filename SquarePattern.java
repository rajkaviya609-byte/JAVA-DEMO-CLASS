class SquarePattern {
    public static void main(String[] args) {

        // Outer loop controls rows
        for (int i = 1; i <= 5; i++) {

            // Inner loop controls columns
            for (int j = 1; j <= 5; j++) {

                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }
    }
}