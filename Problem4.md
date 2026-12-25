### Problem 4 - Double-Ended Circular Queue of Integers (20%)

#### Introduction
A queue is a linear data structure that typically follows the First-In, First-Out (FIFO) principle:
elements are inserted at one end and removed from the other.

A double-ended queue, commonly called a **deque**, extends this functionality by allowing insertion and removal at both ends.

One efficient way to implement a deque is using a circular array. Unlike a conventional array-based implementation, 
a circular array allows the beginning and end of the logical sequence to wrap around the physical boundaries of the underlying array.

In this problem, you will implement a dynamically resizable circular deque using an ordinary Java array. You will manage 
the positions of the `front` and `rear` elements and ensure that insertion and removal operations work correctly, 
including when the array wraps around.

#### Learning Objectives
After completing this problem, you should be able to:
1. Explain the FIFO principle and distinguish queues, deques, and other linear data structures.
2. Explain how circular arrays work and why they are useful for implementing queues.
3. Implement insertion and removal operations at both ends of a deque.
4. Use modular arithmetic to manage circular array indices.
5. Implement dynamic resizing while preserving the logical order of elements.
6. Analyze the time and space complexity of deque operations.

#### Task

+ Implement `IntDeque` class, a double-ended circular queue of integers, according to the API specified in the [IntDeque](src/IntDeque.java) class.
+ You are not supposed to change the API.
+ You are not supposed to use any Java library collections like `ArrayList`, `ArrayDeque`, `LinkedList`, `Stream API` etc.
+ Some API methods have already been implemented during practice session but some are to be implemented on your own.
+ Implement the deque internally as an `int[]` array with resizing when necessary.
+ Add extra fields like `front`, `rear` etc. if needed.
+ Your code will be tested using `JUnit6` unit testing framework.

#### API

+ [x] **done**
+ [ ] **to be done**
+ [ ] `IntDeque()`
+ [ ] `IntDeque(int capacity)`
+ [ ] `void addFirst(int x)`
+ [ ] `int peekFirst()`
+ [ ] `int removeFirst()`
+ [ ] `void addLast(int x)`
+ [ ] `int peekLast()`
+ [ ] `int removeLast()`
+ [x] `boolean isEmpty()`
+ [x] `int getSize()` 
+ [ ] `int[] toArray()`
+ [ ] `String toString()`

#### Questions for Review and Discussion

1. **Queue vs. Deque**: What is the difference between a conventional queue and a deque? Which operations are supported by a deque that are not normally supported by a standard queue?
2. **Circular Array**: Why is a circular array useful when implementing a queue? What problem does it solve compared with a conventional array-based queue?
3. **Index Calculation**: Suppose an array has a capacity of `8` and the `front` index is `6`. What is the physical index of the element located three positions after the `front`? Explain how modular arithmetic is used to calculate this index.
4. **Insertion and Removal**: Describe how you would implement the following operations in a circular array:
    - Insert an element at the `front`.
    - Insert an element at the `rear`.
    - Remove an element from the `front`.
    - Remove an element from the `rear`.
      Which indices need to be updated after each operation?
5. **Wrap-Around**: Suppose a circular array has a capacity of `6`, and the `rear` index is `5`. What should happen when a new element is inserted at the `rear`? Explain why the next physical position is index `0` rather than index `6`.
6. **Resizing**: Suppose a circular array is full, and you need to increase its capacity. Why can you not simply copy the old array into the new array at the same physical indices? Describe how you would preserve the logical order of elements during resizing.
7. **Complexity Analysis**: What are the time complexities of insertion and removal at both ends of a circular deque? Why are these operations O(1) in the usual case? What happens when resizing is necessary? Explain the amortized complexity of these operations.

#### Starter Code Stub

```java
public class IntDeque {
    private int size;
    private int[] array;

    // extra fields may be added, like front, rear etc. if needed

    // no-argument constructor
    public IntDeque(){
        size = 0;
        array = new int[1];
        // needs to be completed
        // your code here
    }

    // custom constructor
    public IntDeque(int capacity){
        size = 0;
        array = new int[capacity];
        // needs to be completed
        // your code here
    }

    // adds x at the beginning
    public void addFirst(int x){
        // your code here
    }

    // returns the first element
    public int peekFirst(){
        // your code here
        return 0;
    }

    // removes and returns the first element
    public int removeFirst(){
        // your code here
        return 0;
    }

    // adds x at the end
    public void addLast(int x){
        // your code here
    }

    // returns the last element
    public int peekLast(){
        return 0;
    }

    // removes and returns the last element
    public int removeLast(){
        // your code here
        return 0;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public int getSize() {
        return size;
    }

    // returns a copy of the deque as an array
    // so that the first element is at position 0
    // and the last element is at position size-1
    public int[] toArray(){
        return null;
    }

    @Override
    public String toString() {
        // should print logical view of the deque from the first element to the last
        // e.g. [5, 3, 6, 7], 5 is the first element, and 7 is the last
        return array.toString();
    }
}
```