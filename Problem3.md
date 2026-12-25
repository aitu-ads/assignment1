### Problem 3 - Singly Linked List of Integers (20%)

#### Introduction
A linked list is a linear data structure in which elements are stored in separate objects called nodes.
Each node contains a value and a reference to the next node in the sequence.

Unlike arrays, linked lists do not require elements to occupy contiguous memory locations.
Their size can grow and shrink dynamically without reallocating a large contiguous memory block.

However, linked lists have different performance characteristics from arrays.
Accessing an arbitrary element requires traversing the list, while inserting or removing elements
at the beginning can be performed in constant time.

In this problem, you will implement a singly linked list using an internal `Node` class.
You will work with node references, list traversal, insertion, deletion, and list reversal.

#### Learning Objectives

After completing this problem, you should be able to:
1. Explain the internal structure of a singly linked list and the role of node references.
2. Implement linked list operations using a custom `Node` class.
3. Manipulate references to insert and remove nodes without losing access to the remaining list.
4. Implement list traversal, reversal, and element removal.
5. Compare the time and space complexity of linked lists and dynamic arrays.

#### Task

+ Implement `IntList` class, a singly linked list of integers, according to the API specified in the [IntList](src/IntList.java) class.
+ You are not supposed to change the API.
+ You are not supposed to use any Java library collections like `ArrayList`, `LinkedList`,  `Stream API` etc.
+ Some API methods have already been implemented during practice session but some are to be implemented on your own.
+ Implement the list as a `Node` internal class.
+ Your code will be tested using `JUnit6` unit testing framework.

#### Questions for Review and Discussion

1. **Node Structure**: What information does a node in a singly linked list contain? What is the purpose of the next reference? What does the next reference of the last node contain?
2. **Array vs. Linked List**: Compare a singly linked list with a dynamic array. What are the advantages and disadvantages of each regarding:
    - Accessing an element by index.
    - Inserting an element at the beginning.
    - Inserting an element at the end.
    - Removing an element.
    - Memory consumption.
3. **Insertion**: Suppose a linked list contains `10 -> 20 -> 30 -> 40`. Describe step by step how to insert a new node containing `25` between `20` and `30`. Which references must be updated? Why is the order of reference updates important?
4. **Deletion**: Suppose you need to remove the node containing `30` from `10 -> 20 -> 30 -> 40`. How can you do this without losing access to the remaining nodes? What special cases must be considered when removing the first or last node?
5. **List Reversal**: Describe an iterative algorithm for reversing a singly linked list. Why are three references (`prev`, `current`, and `next`) commonly used? What is the time and space complexity of this algorithm?
6. **Time Complexity**: Analyze the time complexity of the following operations:
    - Accessing the first element.
    - Accessing the last element (assuming only a `head` reference is maintained).
    - Accessing an element at index `i`.
    - Inserting an element at the beginning.
    - Inserting an element at the end (assuming no `tail` reference).
    - Removing the last element.
7. **Memory and References**: What happens if a node is removed from a linked list but its `next` reference is not updated correctly? Can a linked list contain a cycle? What problems could such a cycle cause during traversal?

#### References
- Cormen et al., Introduction to Algorithms, Chapter 10 - Elementary Data Structures (linked lists).
- Sedgewick & Wayne, Algorithms, Chapter 1.3 - Bags, Queues, and Stacks (linked-list implementations).
- Skiena, The Algorithm Design Manual, Chapter 3 - Data Structures, particularly the discussion of contiguous and linked structures.
- Liang, Introduction to Java Programming and Data Structures, Chapter 20 - Lists, Stacks, Queues, and Priority Queues; Chapter 24 - Implementing Lists, Stacks, Queues, and Priority Queues.
- [Design Linked List (707)](https://leetcode.com/problems/design-linked-list) Implement a linked list with insertion, deletion, and indexed access.
- [Reverse Linked List (206)](https://leetcode.com/problems/reverse-linked-list) Practice reversing a singly linked list iteratively and recursively.
- [Middle of the Linked List (876)](https://leetcode.com/problems/middle-of-the-linked-list) Practice list traversal using two pointers (slow and fast).
- [Linked List Cycle (141)](https://leetcode.com/problems/linked-list-cycle) Understand how cycles can occur and how they can be detected.