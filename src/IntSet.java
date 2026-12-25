public class IntSet {
    private int size;
    private int [] array;

    public IntSet(){
        size = 0;
        array = new int [1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    // add x to the set
    public void add(int x){
        // your code here
    }

    // removes x from the set
    public void remove(int x){
        // your code here
    }

    // returns true if x belongs to the set
    // returns false otherwise
    public boolean contains(int x){
        return false;
    }

    // returns true if this set is a subset of that set
    public boolean isSubsetOf(IntSet that){
        return false;
    }

    // return the mathematical union of this set with that set
    public IntSet union(IntSet that){
        return null;
    }

    // return the mathematical union of this set with that set
    public IntSet intersection(IntSet that){
        return null;
    }

    // return the difference of this and that sets
    // this - that
    public IntSet difference(IntSet that){
        return null;
    }

    // return the symmetric difference of this and that sets
    // this - that
    public IntSet symmetricDifference(IntSet that){
        return null;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size-1; i++) {
            s.append(array[i]+", ");
        }
        if (size>0){
            s.append(array[size-1]);
        }
        s.append("}");
        return s.toString();
    }

    // returns the minimum element of the set
    public int min(){
        return Integer.MIN_VALUE;
    }

    // returns the maximum element of the set
    public int max(){
        return Integer.MAX_VALUE;
    }

    // returns the set as an int[] array
    public int[] toArray(){
        return null;
    }

    static void main() {

    }
}
