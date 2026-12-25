### Problem 1 - Dynamically Resizable Array of Integers (20%)

#### Introduction

Arrays are among the most fundamental data structures in computer science.
They store elements in contiguous memory locations and provide constant-time
access to elements using their indices.  

However, ordinary arrays have a fixed capacity. When an application needs to
store an unknown or changing number of elements, a dynamically resizable array
becomes useful.

In this problem, you will implement a dynamic array that manages its own storage.
You will work with operations such as inserting, removing, accessing, and
modifying elements. You will also implement operations that require manipulating
the contents of the array, including reversing it and removing duplicates.

The implementation will help you understand how dynamic arrays work internally
and why some operations are more expensive than others.

#### Learning Objectives

After completing this problem, you should be able to:
1. Explain how a dynamically resizable array is organized internally.
2. Implement array operations using an ordinary Java array without relying on Java Collections.
3. Understand the relationship between array size and capacity.
4. Analyze the time complexity of array operations, including insertion, deletion, and resizing.
5. Explain the difference between worst-case and amortized time complexity.

#### Task

+ Implement `IntArray`, a dynamically resizable array of integers, according to the API specified in the [IntArray](src/IntArray.java) class.
+ You are not supposed to change the API.
+ You are not supposed to use any Java library collections like `ArrayList` and `Stream API`.
+ Some API methods have already been implemented during practice session but some are to be implemented on your own.
+ Your code will be tested using `JUnit6` unit testing framework.

#### Questions for Review and Discussion

1. **Size vs. Capacity**: What is the difference between the size and capacity of a dynamic array? Why can these values be different?
2. **Resizing**: Suppose an array has a capacity of 8 and is completely full. What happens when you insert one more element? Describe the resizing procedure. What is its time complexity?
3. **Growth Strategy**:   Why do dynamic arrays typically double their capacity instead of increasing it by one element each time they become full? What would happen if the capacity increased by exactly one?
4. **Time Complexity**: Analyze the time complexity of the following operations:
    - Accessing an element by index.
    - Inserting an element at the beginning.
    - Inserting an element at the end.
    - Removing an element from the middle.
    - Searching for an element.
5. **Amortized Analysis**: Appending an element to a dynamic array is sometimes an $O(n)$ operation. Why is the amortized time complexity of repeated append operations $O(1)$?
6. **Memory Management**: What is the difference between the logical size and the allocated memory of a dynamic array? What are the advantages and disadvantages of allocating more memory than currently needed?
7. **Implementation Challenge**: Suppose you need to implement a method that removes all duplicate elements from an array. Describe an algorithm for doing this. What is its time complexity? Can you implement it without using additional arrays?

#### References
+ Cormen et al., Introduction to Algorithms, Chapter 10 - Elementary Data Structures.
+ Sedgewick & Wayne, Algorithms, Chapter 1.3 - Resizing Arrays.
+ Skiena, The Algorithm Design Manual, Chapter 3.1 - Contiguous vs. Linked Data Structures.
+ Liang, Introduction to Java Programming and Data Structures, Chapter 7 - Single-Dimensional Arrays.
+ [Remove Duplicates from Sorted Array (26)](https://leetcode.com/problems/remove-duplicates-from-sorted-array) Practice in-place modification of arrays using two pointers.
+ [Remove Element (27)](https://leetcode.com/problems/remove-element) Practice removing elements in-place while maintaining the relative order of remaining elements.
+ [Move Zeroes (283)](https://leetcode.com/problems/move-zeroes) Practice array manipulation and element shifting.