public class Main {
    public static void main(String[] args) {

        int i = 0;
        while (i <= 24) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        i = 15;
        while (i >= 0) {
            System.out.print(i + " ");
            i--;
        }
        System.out.println();

        i = 0;
        while (i <= 75) {
            System.out.print(i + " ");
            i += 5;
        }
        System.out.println();

        i = 18;
        while (i >= 0) {
            System.out.print(i + " ");
            i -= 2;
        }
        System.out.println();

        for (int row = 1; row <= 7; row += 2) {
            for (int j = 0; j < row; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int row = 1; row <= 10; row++) {
            for (int j = 0; j < row; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int row = 1; row <= 15; row++) {
            for (int j = 0; j < row; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}

