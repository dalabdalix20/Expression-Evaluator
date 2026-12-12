import java.util.EmptyStackException;

public class LinkedStack<T> implements Stack<T> {
    
    private static class Node<T> {
        //Instance Variables:
        T data;
        Node<T> next;
        
        // Constructor:
        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }
    
    //Instance Variables:
    private Node<T> head;
    private int count;
    
    // Constructor:
    public LinkedStack() {
        head = null;
        count = 0;
    }

    
    @Override
    public void push(T item) {
        //create new node , add to the begining of the list(points to the current head)
        head = new Node<>(item, head);
        count++;
    }

    @Override
    public T pop() {
        // check if stack is empty
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T item = head.data;
        // move head
        head = head.next;
        count--;
        return item;
    }

    @Override
    public T peek() {
        // check if stack is empty
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return head.data;
    }

    @Override
    public boolean isEmpty() {
        // true if empty, false if not
        return head == null;
    }

    @Override
    public int size() {
        // #elements
        return count;
    }
}