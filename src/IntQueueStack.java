public class IntQueueStack implements IntStack{
    private IntQueue q1, q2;

    public IntQueueStack(){
        q1 = new IntListQueue();
        q2 = new IntListQueue();
        // your code here if needed
    }

    @Override
    public void push(int x) {
        // your code here
    }

    @Override
    public int pop() {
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
        // your code here
        return q1.toString();
    }

    static void main() {
        IntStack s = new IntQueueStack();
        System.out.println(s);
        // your code here if needed
    }
}