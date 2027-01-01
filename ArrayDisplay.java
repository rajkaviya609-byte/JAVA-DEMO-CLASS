import java.util.Scanner;

class ArrayDisplay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Array elements are:");

        for(int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
    }
}

/*import java.util.Scanner;

class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int sum = 0;

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];
        }

        System.out.println("Sum = " + sum);
    }
}*/



/*import java.util.Scanner;

class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];

        for(int i = 1; i < 5; i++) {
            if(a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Largest = " + max);
    }
}*/


/*import java.util.Scanner;

class ArrayReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Reverse array:");

        for(int i = 4; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
    }
}*/


/*import java.util.Scanner;

class ArraySort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {

                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.println("Ascending order:");
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
        sc.close();
    }
}*/



