public class IntStackQueue implements IntQueue{
    private IntStack s1, s2;

    public IntStackQueue(){
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
        // your code here if needed
    }

    @Override
    public void enqueue(int x) {
        // your code here
    }

    @Override
    public int dequeue() {
        // your code here
        return 0;
    }

    @Override
    public int peek() {
        // your code here
        return 0;
    }

    @Override
    public boolean empty() {
        // your code here
        return false;
    }

    @Override
    public String toString() {
        // your code here if needed
        return s1.toString();
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        System.out.println(q);
    }

}
