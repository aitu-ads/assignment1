### Problem 2 - Set of Integers (20%)

#### Introduction

A set is a collection of distinct elements. Unlike an ordinary array or list,
a set does not allow duplicate elements. Sets are widely used in algorithms 
involving searching, membership testing, mathematical operations,
and removing duplicates.

In this problem, you will implement a set of integers using a sorted array
as its internal representation.

Maintaining elements in sorted order introduces an interesting trade-off.
Searching can be performed efficiently using binary search, but inserting 
and removing elements may require shifting existing elements.

You will also implement fundamental set operations, including union, intersection, 
difference, and symmetric difference.

#### Learning Objectives

After completing this problem, you should be able to:
1. Explain the mathematical properties of a set and distinguish it from an ordinary array or list.
2. Implement a set using a sorted array while maintaining uniqueness and ordering.
3. Apply binary search to implement efficient membership testing.
4. Implement fundamental set operations.
5. Analyze the time complexity of set operations and understand the trade-offs of using a sorted array.

#### Task

+ Implement `IntSet` class, a set of integers, according to the API specified in the [IntSet](src/IntSet.java) class.
+ You are not supposed to change the API.
+ You are not supposed to use any Java library collections like `ArrayList`, `HashSet`, `TreeSet`, `Stream API`, `Arrays.binarySearch()` etc.
+ Some API methods have already been implemented during practice session but some are to be implemented on your own.
+ Implement the set as a **sorted array of integers** internally for better time efficiency of the operations.
+ Your code will be tested using `JUnit6` unit testing framework.

#### Questions for Review and Discussion

1. **Set Properties**: What are the main properties of a mathematical set? Why does a set not contain duplicate elements? Does the order in which elements are inserted affect the final set?
2. **Sorted Representation**: Why might we choose a sorted array to implement a set instead of an unsorted array? What are the advantages and disadvantages of this approach?
3. **Searching**: How can binary search be used to implement the `contains(x)` operation? What is its time complexity? Why is binary search not directly applicable to an unsorted array?
4. **Insertion and Removal**: Suppose a sorted array contains `[2, 5, 8, 12, 17]`. Describe how you would insert `10` while maintaining the sorted order. How many elements might need to be shifted? What is the worst-case time complexity?
5. **Set Operations**: Given two sets:
    - $A = \{1, 3, 5, 7, 9\}$
    - $B = \{3, 4, 5, 8, 9\}$  
      Calculate:
    - $A \cup B$ (union)
    - $A \cap B$ (intersection)
    - $A \setminus B$ (difference)
    - $A \triangle B$ (symmetric difference)  
      Explain the difference between set difference and symmetric difference.
6. **Efficient Algorithms**: Suppose two sets are represented as sorted arrays of sizes $n$ and $m$. How can you compute their intersection using a two-pointer technique? What is its time complexity? How does it compare with performing binary search for every element?
7. **Alternative Implementations**: How would the implementation of a set differ if you used:
    - An unsorted array?
    - A sorted linked list?
    - A hash table?  
      Compare these implementations in terms of searching, insertion, removal, and memory usage.

#### References

- Cormen et al., Introduction to Algorithms, Chapter 10 - Elementary Data Structures; Chapter 11 - Hash Tables.
- Sedgewick & Wayne, Algorithms, Chapter 1.2 - Data Abstraction; Chapter 3.1 - Symbol Tables; Chapter 3.4 - Hash Tables.
- Skiena, The Algorithm Design Manual, Chapter 3 - Data Structures.
- Liang, Introduction to Java Programming and Data Structures, Chapter 21 - Sets and Maps; Chapter 24 - Implementing Lists, Stacks, Queues, and Priority Queues.
- [Intersection of Two Arrays (349)](https://leetcode.com/problems/intersection-of-two-arrays) Find common elements between two arrays. Understand the relationship between arrays and sets.
- [Intersection of Two Arrays II (350)](https://leetcode.com/problems/intersection-of-two-arrays-ii) Explore how the treatment of duplicate elements changes the problem.
- [Contains Duplicate (217)](https://leetcode.com/problems/contains-duplicate) Practice detecting duplicate values using different data structures.
- [Design HashSet (705)](https://leetcode.com/problems/design-hashset) Implement a set from scratch and compare a hash-based implementation with your sorted-array implementation.