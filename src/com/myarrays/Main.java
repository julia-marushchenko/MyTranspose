/**
 *  Java program to convert columns into rows of 2 dimansional array.
 */

package com.myarrays;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an array.
        int[][] array = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        // Printing the array.
        for (int index = 0; index < array.length; index++) {
            for (int index1 = 0; index1 < array[0].length; index1++) {
                System.out.print(array[index][index1] + " ");
            }

            // Next line \n.
            System.out.println();
        }

        // Transposing the array.
        int[][] arrayTransposed = new int[array.length][array[0].length];
        for (int index = 0; index < array.length; index++) {
            for (int index1 = 0; index1 < array[0].length; index1++) {
                arrayTransposed[index][index1] = array[index1][index];
            }
        }


        System.out.println("************************");
        // Printing the new transposed array.
        for (int index = 0; index < arrayTransposed.length; index++) {
            for (int index1 = 0; index1 < arrayTransposed[0].length; index1++) {
                System.out.print(arrayTransposed[index][index1] + " ");
            }

            // Next line \n.
            System.out.println();
        }
    }
}
