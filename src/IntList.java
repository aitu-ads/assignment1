import java.util.LinkedList;

public class IntList {
    int size;
    Node head;

    public IntList(){
        size = 0;
        head = null;
    }

    // creates a list from the elements of an array
    public IntList(int [] array){
        // your code here
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void addFirst(int x){
        head = new Node(x,head);
        size++;
    }

    public void addLast(int x){
        Node last = new Node(x,null);
        if (head==null){
            head = last;
        } else {
            Node i = head;
            while(i.next!=null){
                i=i.next;
            }
            i.next = last;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while(i!=null){
            s.append(i.x);
            s.append("->");
            i=i.next;
        }
        s.append("null");
        return s.toString();
    }

    public void add(int i, int x){
        // your code here
    }

    public int removeFirst(){
        // your code here
        return 0;
    }

    public int removeLast(){
        // your code here
        return 0;
    }

    public int remove(int i){
        // your code here
        return 0;
    }

    public int get(int i){
        // your code here
        return -1;
    }

    public int set(int i, int x){
        // your code here
        return -1;
    }

    // reverses the list in-place (re-arranges the links)
    public void reverse(){
        // your code here
    }

    // removes all elements that are equal to x
    public void removeElements(int x){
        // your code here
    }

    // appends all elements from the array in the same order they appear in the array
    public void addAll(int [] array){

    }

    // coverts the list to an array of values
    public int[] toArray(){
        return null;
    }

    class Node{
        int x;
        Node next;
        Node(int x, Node next){
            this.x = x;
            this.next = next;
        }
    }

    static void main() {
        IntList list = new IntList();
        System.out.println(list);
        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);
        System.out.println(list);
    }
}