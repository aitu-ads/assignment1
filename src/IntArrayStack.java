public class IntArrayStack implements IntStack{
    private IntArray stack;

    public IntArrayStack(){
        stack = new IntArray();
    }

    @Override
    public void push(int x) {

    }

    @Override
    public int pop() {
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
        return stack.toString();
    }

    static void main() {
        IntArrayStack s = new IntArrayStack();
        System.out.println(s);
    }
}
