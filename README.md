# Sorting Algorithm Performance Comparison (Java)

A Java program that reads integers from a text file, sorts them using three different sorting algorithms, and compares their execution times. The program demonstrates how input order affects the performance of Bubble Sort, Selection Sort, and Insertion Sort.

## Features

* Reads integer data from a text file
* Automatically determines the number of integers in the file
* Stores the data in an array
* Creates identical copies of the array so each sorting algorithm uses the same input
* Implements:

  * Bubble Sort
  * Selection Sort
  * Insertion Sort
* Measures execution time using `System.nanoTime()`
* Displays the runtime of each sorting algorithm in milliseconds
* Prints the sorted array after sorting

## Technologies Used

* Java
* Arrays
* File I/O
* Scanner
* Methods
* Loops
* Performance benchmarking

## How It Works

1. Reads all integers from a text file.
2. Counts how many integers are in the file.
3. Stores the values in an array.
4. Creates three copies of the array.
5. Sorts each copy using a different algorithm.
6. Records how long each algorithm takes to complete.
7. Prints the execution times and the final sorted array.

## Sorting Algorithms

### Bubble Sort

* Compares adjacent elements and swaps them if they are out of order.
* Repeats passes until the array is sorted.
* Time Complexity:

  * Best: **O(n)**
  * Average: **O(n²)**
  * Worst: **O(n²)**

### Selection Sort

* Finds the smallest element in the unsorted portion and places it in its correct position.
* Time Complexity:

  * Best: **O(n²)**
  * Average: **O(n²)**
  * Worst: **O(n²)**

### Insertion Sort

* Builds the sorted array one element at a time by inserting each value into its proper position.
* Time Complexity:

  * Best: **O(n)**
  * Average: **O(n²)**
  * Worst: **O(n²)**

## Running the Program

1. Clone this repository:

2. Place the input text file (such as "reverse_sorted_medium.txt") in the project directory.

3. Compile and run "App.java".

## Learning Objectives

This project demonstrates:

* Implementation of classic sorting algorithms
* Working with arrays
* Reading data from files
* Measuring algorithm performance
* Comparing time complexities
* Writing modular Java methods

## License

This project was created as an educational Java assignment and is available for learning and personal use.
