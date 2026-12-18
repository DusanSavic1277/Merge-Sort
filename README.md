Merge Sort Algorithm in Java

About the Project:
This project is a simple implementation of the Merge Sort sorting algorithm using Java.
The program generates an array of 10 random integers, displays the original array, sorts it using the Merge Sort algorithm, and then prints the sorted array.
The main goal of this project is to understand and practice the Divide and Conquer approach to sorting algorithms, as well as recursion and array manipulation in Java.

Technologies Used:
- Java
- Java Standard Library
- java.util.Random

Algorithm Merge Sort

Merge Sort is a recursive sorting algorithm based on the Divide and Conquer technique.
It works in three main steps:

1. Divide – Splits the array into two smaller subarrays.
2. Conquer – Recursively sorts both subarrays.
3. Merge – Combines the sorted subarrays into one sorted array.

How to Run
1. Clone this repository:

   ```bash
   git clone https://github.com/YOUR-USERNAME/MergeSort.git
   ```

2. Navigate to the project directory:

   ```bash
   cd MergeSort
   ```

3. Compile the Java source file:

   ```bash
   javac -d . MergeSort.java
   ```

4. Run the program:

   ```bash
   java mergesort.MergeSort
   ```

Example Output

```text
Before
7 2 9 1 5 3 8 4 6 0

After
0 1 2 3 4 5 6 7 8 9
```

Note: The numbers are randomly generated, so the output will be different each time the program runs.

Time and Space Complexity

| Complexity | Performance |
|---|---|
| Best Case | O(n log n) |
| Average Case | O(n log n) |
| Worst Case | O(n log n) |
| Space Complexity | O(n) |

Learning Objectives

Through this project, I practiced:

- Understanding the Merge Sort algorithm.
- Applying the Divide and Conquer approach.
- Working with recursion.
- Splitting and merging arrays.
- Using Java arrays and loops.
- Generating random numbers with the Random class.
