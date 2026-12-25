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