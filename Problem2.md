## Problem 2 - Set of Integers (20%)

+ Implement `IntSet` class, a set of integers, according to the API specified in the [IntSet](src/IntSet.java) class.
+ You are not supposed to change the API.
+ You are not supposed to use any Java library collections like `ArrayList`, `HashSet`, `TreeSet`, `Stream API` etc.
+ Test your implemented methods in the `IntSet.main()`.
+ Some API methods have already been implemented during practice session but some are to be implemented on your own.
+ Implement the set as a **sorted array of integers** internally for better time efficiency of the operations.

### The API

+ [x] `IntSet()`
+ [x] `getSize()`
+ [x] `boolean isEmpty()`
+ [ ] `void add(int x)`
+ [ ] `void remove(int x)`
+ [ ] `boolean contains(int x)`
+ [ ] `boolean isSubsetOf(IntSet that)`
+ [ ] `IntSet union(IntSet that)`
+ [ ] `IntSet intersection(IntSet that)`
+ [ ] `IntSet difference(IntSet that)`
+ [ ] `IntSet symmetricDifference(IntSet that)`
+ [x] `String toString()`
+ [ ] `int min()`
+ [ ] `int max()`
+ [ ] `int[] toArray()`
