public class IntListQueue implements IntQueue{
    private IntList queue;

    IntListQueue(){
        queue = new IntList();
    }

    @Override
    public void enqueue(int x) {

    }

    @Override
    public int dequeue() {
        return 0;
    }

    @Override
    public int peek() {
        return 0;
    }

    @Override
    public boolean empty() {
        return false;
    }

    @Override
    public String toString() {
        return queue.toString();
    }

    static void main() {
        IntListQueue q = new IntListQueue();
        System.out.println(q);
    }
}
