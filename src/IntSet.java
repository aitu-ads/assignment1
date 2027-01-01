public class IntSet {
    private int size;
    private int[] array;

    public IntSet() {
        size = 0;
        array = new int[1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Find the first position not less than x
    private int lowerBound(int x) {
        int left = 0;
        int right = size;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    // Increase array capacity when necessary
    private void ensureCapacity() {
        if (size == array.length) {
            int[] newArray = new int[array.length * 2];

            for (int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }

            array = newArray;
        }
    }

    // Append an element in sorted order
    private void append(int x) {
        ensureCapacity();
        array[size] = x;
        size++;
    }

    // Add x to the set
    public void add(int x) {
        int index = lowerBound(x);

        if (index < size && array[index] == x) {
            return;
        }

        ensureCapacity();

        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }

        array[index] = x;
        size++;
    }

    // Removes x from the set
    public void remove(int x) {
        int index = lowerBound(x);

        if (index == size || array[index] != x) {
            return;
        }

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }

        size--;
    }

    // Returns true if x belongs to the set
    public boolean contains(int x) {
        int index = lowerBound(x);

        return index < size && array[index] == x;
    }

    // Returns true if this set is a subset of that set
    public boolean isSubsetOf(IntSet that) {
        if (this.size > that.size) {
            return false;
        }

        int i = 0;
        int j = 0;

        while (i < this.size && j < that.size) {
            if (this.array[i] == that.array[j]) {
                i++;
                j++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                return false;
            }
        }

        return i == this.size;
    }

    // Returns the union of two sets
    public IntSet union(IntSet that) {
        IntSet result = new IntSet();

        int i = 0;
        int j = 0;

        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.append(this.array[i]);
                i++;
            } else if (this.array[i] > that.array[j]) {
                result.append(that.array[j]);
                j++;
            } else {
                result.append(this.array[i]);
                i++;
                j++;
            }
        }

        while (i < this.size) {
            result.append(this.array[i]);
            i++;
        }

        while (j < that.size) {
            result.append(that.array[j]);
            j++;
        }

        return result;
    }

    // Returns the intersection of two sets
    public IntSet intersection(IntSet that) {
        IntSet result = new IntSet();

        int i = 0;
        int j = 0;

        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                i++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                result.append(this.array[i]);
                i++;
                j++;
            }
        }

        return result;
    }

    // Returns the difference of this and that sets
    public IntSet difference(IntSet that) {
        IntSet result = new IntSet();

        int i = 0;
        int j = 0;

        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.append(this.array[i]);
                i++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                i++;
                j++;
            }
        }

        while (i < this.size) {
            result.append(this.array[i]);
            i++;
        }

        return result;
    }

    // Returns the symmetric difference of two sets
    public IntSet symmetricDifference(IntSet that) {
        IntSet result = new IntSet();

        int i = 0;
        int j = 0;

        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.append(this.array[i]);
                i++;
            } else if (this.array[i] > that.array[j]) {
                result.append(that.array[j]);
                j++;
            } else {
                i++;
                j++;
            }
        }

        while (i < this.size) {
            result.append(this.array[i]);
            i++;
        }

        while (j < that.size) {
            result.append(that.array[j]);
            j++;
        }

        return result;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();

        s.append("{");

        for (int i = 0; i < size - 1; i++) {
            s.append(array[i] + ", ");
        }

        if (size > 0) {
            s.append(array[size - 1]);
        }

        s.append("}");

        return s.toString();
    }

    // Returns the minimum element of the set
    public int min() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }

        return array[0];
    }

    // Returns the maximum element of the set
    public int max() {
        if (isEmpty()) {
            return Integer.MAX_VALUE;
        }

        return array[size - 1];
    }

    // Returns the set as an int[] array
    public int[] toArray() {
        int[] result = new int[size];

        for (int i = 0; i < size; i++) {
            result[i] = array[i];
        }

        return result;
    }

    static void main() {

    }
}
