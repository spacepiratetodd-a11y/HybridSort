Hybrid Sorting Algorithm Project

Overview
This project compares the performance of Quicksort, Insertion Sort, and a Hybrid Sort algorithm.
The Hybrid Sort uses Quicksort to partition large portions of an array and switches to Insertion Sort when the size of a subarray becomes less than or equal to a configurable threshold value.

Files
- Main.java
- Quicksort.java
- InsertionSort.java
- HybridSort.java
- Project Report.pdf

Running the Program
1. Compile all Java source files.
javac hybridsort/*.java

2. Run the Main class.
java hybridsort.Main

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

Author
Todd Brewer
Metropolitan State University of Denver