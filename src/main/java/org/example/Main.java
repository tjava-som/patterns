package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
//        pattern1(7);
//        pattern2(8);
//        pattern3(8);
//        pattern4(8);
//        pattern5(8);
//        pattern6(8);
//        pattern7(8);
//        pattern8(8);
//        pattern9(5);
//        pattern10(5);
//        pattern11(5);
//        pattern12(5);
//        pattern13(5);
//        pattern14(5);
//        pattern15(5);
//        pattern16(9);
//        pattern17(5);
//        pattern18(5);
//        pattern19(5);
        pattern20(5);
    }

    /*
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
        1 2 3 4 5 6
        1 2 3 4 5 6 7
    */
    public static void pattern1(int n) {
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*
    *
        1 2 3 4 5 6 7
        1 2 3 4 5 6
        1 2 3 4 5
        1 2 3 4
        1 2 3
        1 2
        1
    * */
    public static void pattern2(int n) {
        for (int i = n; i > 1; i--) {
            for (int j = 1; j < i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*
    *
        1
        2 2
        3 3 3
        4 4 4 4
        5 5 5 5 5
        6 6 6 6 6 6
        7 7 7 7 7 7 7
    * */
    public static void pattern3(int n) {
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }


    /*
    *
        7 7 7 7 7 7 7
        6 6 6 6 6 6
        5 5 5 5 5
        4 4 4 4
        3 3 3
        2 2
        1
* */
    public static void pattern4(int n) {
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }


    /*
   *
        7
        7 6
        7 6 5
        7 6 5 4
        7 6 5 4 3
        7 6 5 4 3 2
        7 6 5 4 3 2 1
* * */
    public static void pattern5(int n) {
        for (int i = n; i > 0; i--) {
            for (int j = n; j >= i; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*
   *
        7 6 5 4 3 2 1
        7 6 5 4 3 2
        7 6 5 4 3
        7 6 5 4
        7 6 5
        7 6
        7
* * */
    public static void pattern6(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = n; j >= i; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*
*
        1
        2 1
        3 2 1
        4 3 2 1
        5 4 3 2 1
        6 5 4 3 2 1
        7 6 5 4 3 2 1
* * */
    public static void pattern7(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*

        6 5 4 3 2 1
        5 4 3 2 1
        4 3 2 1
        3 2 1
        2 1
        1

    * */
    public static void pattern8(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*

        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
        1 2 3 4
        1 2 3
        1 2
        1

    * */
    public static void pattern9(int n) {
        int point = 0;
        for (int i = 1; i <= (2 * n - 1); i++) {
            if (i <= n) point++;
            else point--;
            for (int j = 1; j <= point; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    /*

        1 2 3 4 5
        1 2 3 4
        1 2 3
        1 2
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5

* */
    public static void pattern10(int n) {
        int point = 5;
        for (int i = 1; i <= (2 * n - 1); i++) {
            for (int j = 1; j <= point; j++) {
                System.out.print(j + " ");
            }
            if (i < n) point--;
            else point++;
            System.out.println();
        }
    }


    /*

1
1 2 1
1 2 3 2 1
1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1
1 2 3 4 5 6 5 4 3 2 1
1 2 3 4 5 6 7 6 5 4 3 2 1

* */
    public static void pattern11(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    /*

            1
          1 2
        1 2 3
      1 2 3 4
    1 2 3 4 5
  1 2 3 4 5 6
1 2 3 4 5 6 7

* */
    public static void pattern12(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    /*

    1 2 3 4 5
      1 2 3 4
        1 2 3
          1 2
            1

* */
    public static void pattern13(int n) {
        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    /*

            1
          2 1
        3 2 1
      4 3 2 1
    5 4 3 2 1

* */
    public static void pattern14(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    /*

    5 4 3 2 1
      4 3 2 1
        3 2 1
          2 1
            1

* */
    public static void pattern15(int n) {
        for (int i = 5; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


    /*

1 2 3 4 5
  2 3 4 5
    3 4 5
      4 5
        5
      4 5
    3 4 5
  2 3 4 5
1 2 3 4 5

* */
    public static void pattern16(int n) {
        int pointer = 0;
        for (int i = 1; i <= 2 * n - 1; i++) {

            for (int j = 1; j <= pointer; j++) {
                System.out.print("  ");
            }

            for (int j = pointer + 1; j <= n; j++) {
                System.out.print(j + " ");
            }

            if (i < n) {
                pointer++;
            } else {
                pointer--;
            }

            System.out.println();
        }
    }


    /*

      1
     1 2
    1 2 3
   1 2 3 4
  1 2 3 4 5
 1 2 3 4 5 6
1 2 3 4 5 6 7

* */
    public static void pattern17(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*

    1
   2 3
  3 4 5
 4 5 6 7
5 6 7 8 9

* */
    public static void pattern18(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            for (int j = i; j <= 2*i-1; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }


    /*

      1
     2 2
    3 3 3
   4 4 4 4
  5 5 5 5 5
 6 6 6 6 6 6
7 7 7 7 7 7 7

* */
    public static void pattern19(int n) {
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            for (int j = n-i+1; j <= n; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }


    /*

7 7 7 7 7 7 7
 6 6 6 6 6 6
  5 5 5 5 5
   4 4 4 4
    3 3 3
     2 2
      1

* */
    public static void pattern20(int n) {
        for (int i = n; i >=1; i--) {

            for (int j = 1; j <= n-i; j++) {
                System.out.print(" ");
            }

            for (int j = n-i+1; j <= n; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

}