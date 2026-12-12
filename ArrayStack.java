import java.util.EmptyStackException;

public class ArrayStack<T> implements Stack<T> {
    //Instance Variables:
    private T[] data;
    private int top=-1;
    private static final int DEFAULT_CAPACITY = 16;
    
    // Constructor:
    public ArrayStack() {
     data = (T[]) new Object[DEFAULT_CAPACITY];
    }

    @Override
    public void push(T item) {
        // check if array is full
        if (top+1 == data.length) {
            //double size
            resize(data.length * 2);
        }
        // move top then add
        data[++top] = item;
    }

    @Override
    public T pop() {
        // check if stack is empty
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T temp = data[top];
        data[top] = null;// Hard delete, to prevent memory leak
        top--;
        return temp;
    }

    @Override
    public T peek() {
        // check if stack is empty
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data[top];
    }

    @Override
    public boolean isEmpty() {
        // true if empty, false if not
        return top < 0;
    }

    @Override
    public int size() {
        //index+1
        return top+1;
    }

    private void resize(int newCapacity) {
        //create a new array double the size
        T[] newData = (T[]) new Object[newCapacity];
        // copy all elements from data to the new array
        System.arraycopy(data, 0, newData, 0, top+1);
        data = newData;
    }
}
