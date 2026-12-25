### Problem 5 - Stack/Queue of Integers (20%)

#### Introduction

Stacks and queues are two fundamental abstract data types used in many algorithms and applications.

A stack follows the Last-In, First-Out (LIFO) principle: the last element inserted is the first one removed. 
A queue follows the First-In, First-Out (FIFO) principle: the first element inserted is the first one removed.

Although stacks and queues have different interfaces, they can be implemented using other data structures.

In this problem, you will explore several implementation strategies:
- Implementing a stack using a dynamic array.
- Implementing a queue using a singly linked list.
- Implementing a stack using two queues.
- Implementing a queue using two stacks.

The most interesting part of this problem is implementing one abstract data type using another. 
You will need to understand how the underlying data structures behave and how their operations can be combined 
to reproduce different ordering principles.


#### Learning Objectives

After completing this problem, you should be able to:

1. Explain the LIFO and FIFO principles and distinguish stacks from queues.
2. Implement a stack using a dynamically resizable array.
3. Implement a queue using a singly linked list.
4. Implement a stack using two queues.
5. Implement a queue using two stacks.
6. Analyze the time complexity of operations in different implementations.
7. Understand how abstract data types can be implemented using other abstract data types.


#### Task

In this problem you are to implement [IntStack](src/IntStack.java) and [IntQueue](src/IntQueue.java) interfaces (overall 4 classes).

1. [IntArrayStack](src/IntArrayStack.java) implements [IntStack](src/IntStack.java) using internally [IntArray](src/IntArray.java).
2. [IntListQueue](src/IntListQueue.java) implements [IntQueue](src/IntQueue.java) using internally [IntList](src/IntList.java).
3. [IntQueueStack](src/IntQueueStack.java) implements [IntStack](src/IntStack.java) using internally two instances of [IntListQueue](src/IntListQueue.java).
4. [IntStackQueue](src/IntStackQueue.java) implements [IntQueue](src/IntQueue.java) using internally two instances of [IntArrayStack](src/IntArrayStack.java).

You are not supposed to change the API.  
You are not supposed to use any Java library collections like `ArrayList`, `LinkedList`, `ArrayDeque`, `Stack`, `Queue` and `Stream API`, etc.

Your code will be tested using `JUnit6` unit testing framework.

#### Questions for Review and Discussion

1. **Stack vs. Queue**: Explain the difference between the LIFO and FIFO principles. Give two practical examples where stacks are used and two examples where queues are used.
2. **Stack Using an Array**: How can a stack be implemented using a dynamic array? Which end of the array should be used for insertion and removal? What are the time complexities of `push` and `pop`?
3. **Queue Using a Linked List**: How can a queue be implemented using a singly linked list? Why is it useful to maintain both `head` and `tail` references? What would happen to the time complexity of `enqueue` operations if only a `head` reference were maintained?
4. **Stack Using Two Queues**: Suppose you have two empty queues, `Q1` and `Q2`. How can you implement a stack using these queues? Describe the operations required to implement `push` and `pop`. What are their time complexities in your chosen approach?
5. **Queue Using Two Stacks**: Suppose you have two empty stacks, `S1` and `S2`. How can you implement a queue using these stacks? Explain how the `enqueue` and `dequeue` operations work. Why is it not necessary to transfer all elements between the stacks after every operation?
6. **Amortized Complexity**: In a queue implemented using two stacks, an element may be transferred from one stack to another. How many times can a particular element be transferred during its lifetime? Explain why enqueue and dequeue operations have amortized $O(1)$ complexity.
7. **Comparison of Implementations**: Compare the following implementations:
    - Stack using a dynamic array.
    - Queue using a linked list.
    - Stack using two queues.
    - Queue using two stacks.  
  Which implementations provide constant-time operations in the usual case? Which operations might require moving multiple elements? Discuss the trade-offs.

#### Reference

- Cormen et al., Introduction to Algorithms, Chapter 10 - Elementary Data Structures (queues).
- Sedgewick & Wayne, Algorithms, Chapter 1.3 - Bags, Queues, and Stacks.
- Skiena, The Algorithm Design Manual, Chapter 3 - Data Structures (stacks and queues).
- Liang, Introduction to Java Programming and Data Structures, Chapter 20 - Lists, Stacks, Queues, and Priority Queues; Chapter 24 - Implementing Lists, Stacks, Queues, and Priority Queues.
- [Design Circular Deque (641)](https://leetcode.com/problems/design-circular-deque) Implement a circular deque supporting insertion and removal at both ends.
- [Design Circular Queue (622)](https://leetcode.com/problems/design-circular-queue) Understand circular indexing, front/rear management, and full/empty conditions.
- [Implement Queue using Stacks (232)](tps://leetcode.com/problems/implement-queue-using-stacks) Explore another way of implementing a queue using different underlying structures.
- [Implement Stack using Queues (225)](https://leetcode.com/problems/implement-stack-using-queues) Explore another way of implementing a queue using different underlying structures.
