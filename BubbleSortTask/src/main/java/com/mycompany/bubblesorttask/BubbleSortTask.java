/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bubblesorttask;

/**
 * This program implements the Bubble Sort algorithm based on the provided pseudocode.
 * I have added both ascending and descending sorting options, along with a swap counter
 * to demonstrate the internal workings of the algorithm.
 *
 * @author Student
 */
public class BubbleSortTask {

    /**
     * this will sort the given integer array in ascending order using the Bubble Sort algorithm.
     *
     */
    public void bubbleSort(int[] array) {
        int n = array.length;

        // Outer loop: i represents the number of passes completed
        for (int i = 0; i < n - 1; i++) {

            // Inner loop: compare adjacent elements up to the unsorted part
            for (int j = 0; j < n - i - 1; j++) {

                // If the left element is greater than the right, swap them
                if (array[j] > array[j + 1]) {
                    // Swap logic using a temporary variable
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the array in descending order as an optional enhancement.
     * I change only the comparison operator from '>' to '<'.
     *
     * @param array ,the array to be sorted in descending order
     */
    public void bubbleSortDescending(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Swap if the left element is smaller than the right (for descending)
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the array and additionally returns the total number of swaps performed.
     * This is another optional bonus feature that helps analyze algorithm performance.
     *
     * @param array the array to be sorted
     * @return the number of swaps executed during sorting
     */
    public int bubbleSortWithSwapCount(int[] array) {
        int n = array.length;
        int swapCount = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Perform swap
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapCount++;
                }
            }
        }
        return swapCount;
    }

    /**
     * Utility method to print the contents of an integer array.
     * I use it to display the array before and after sorting.
     *
     * @param array the array to be printed
     */
    public void printArray(int[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    /**
     * Main method – serves as the test harness for my Bubble Sort implementation.
     * I create a sample array, display it, sort it in ascending order,
     * and then show the result. Additionally, I demonstrate the descending sort
     * and the swap counter to fulfill the bonus challenges.
     */
    public static void main(String[] args) {
        BubbleSortTask sorter = new BubbleSortTask();

        // Sample array given in the instructions
        int[] sampleArray = {5, 2, 9, 1, 6};

        // Ascending sort demonstration 
        System.out.println("-_-_-_-_-_- Ascending Bubble Sort -_-_-_-_-_-");
        System.out.print("Original array: ");
        sorter.printArray(sampleArray);

        // here create a copy for ascending sort because we will reuse the original for descending
        int[] arrayForAscending = sampleArray.clone();
        sorter.bubbleSort(arrayForAscending);
        System.out.print("Sorted ascending: ");
        sorter.printArray(arrayForAscending);

        // Bonus 1: Descending sort 
        System.out.println("\n-_-_-_-_-_-Descending Bubble Sort (Bonus) -_-_-_-_-_-");
        int[] arrayForDescending = sampleArray.clone();
        sorter.bubbleSortDescending(arrayForDescending);
        System.out.print("Sorted descending: ");
        sorter.printArray(arrayForDescending);

        // Bonus 2: Swap count demonstration 
        System.out.println("\n-_-_-_-_-_-Swap Count Analysis (Bonus) -_-_-_-_-_-");
        int[] arrayForSwapCount = sampleArray.clone();
        System.out.print("Before sorting: ");
        sorter.printArray(arrayForSwapCount);
        int swaps = sorter.bubbleSortWithSwapCount(arrayForSwapCount);
        System.out.print("After sorting:  ");
        sorter.printArray(arrayForSwapCount);
        System.out.println("Total number of swaps performed: " + swaps);
    }
}