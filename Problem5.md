## Problem 5 - Stack/Queue of Integers (20%)

In this problem you are to implement [IntStack](src/IntStack.java) and [IntQueue](src/IntQueue.java) interfaces (overall 4 classes).

1. [IntArrayStack](src/IntArrayStack.java) implements [IntStack](src/IntStack.java) using internally [IntArray](src/IntArray.java).
2. [IntListQueue](src/IntListQueue.java) implements [IntQueue](src/IntQueue.java) using internally [IntList](src/IntList.java).
3. [IntQueueStack](src/IntQueueStack.java) implements [IntStack](src/IntStack.java) using internally two instances of [IntListQueue](src/IntListQueue.java).
4. [IntStackQueue](src/IntStackQueue.java) implements [IntQueue](src/IntQueue.java) using internally two instances of [IntArrayStack](src/IntArrayStack.java).

You are not supposed to change the API.  
You are not supposed to use any Java library collections like `ArrayList`, `LinkedList`, `ArrayDeque`, `Stack`, `Qeuueu` and `Stream API`, etc.  
