Hybrid Sorting Algorithm Project

Overview
This project compares the performance of Quicksort, Insertion Sort, and a Hybrid Sort algorithm.
The Hybrid Sort uses Quicksort to partition large portions of an array and switches to
Insertion Sort when the size of a subarray becomes less than or equal to a
configurable threshold value.

Files
- Main.java
- Quicksort.java
- InsertionSort.java
- HybridSort.java
- Project Report.pdf

Running the Program
1. Download and extract the HybridSort project files to your local machine.
2. Import the project into your preferred Java IDE (Eclipse was used for development and testing).
3. Locate and open the Main.java file in the hybridsort package.
4. Run Main.java as a Java Application.
	- To test different array sizes or Hybrid Sort thresholds, modify the following variables near the top of Main.java:
	private static final int[] THRESHOLDS = {4, 8, 16, 32};
	private static final int[] SIZES = {100, 1000, 10000};
5. The program will:
	- Run edge-case tests using empty arrays, single-element arrays, and arrays containing duplicate values.
	- Generate random and nearly sorted arrays of sizes 100, 1,000, and 10,000.
	- Compare the execution times of Quicksort, Insertion Sort, and Hybrid Sort.
	- Display the execution time results in nanoseconds.

Experiment Settings
Threshold values tested:
- 4
- 8
- 16
- 32

Array sizes tested:
- 100
- 1,000
- 10,000

Input patterns:
- Random
- Nearly Sorted

I also chose to JavaDoc all my methods rather than a ton of // comments throughout the program.

Author
Todd Brewer
Metropolitan State University of Denver