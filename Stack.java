public interface Stack<T> {
    /**
     * adds adn element on top of the stack
     */
    void push(T item);
    
    /**
     * displays and removes the top element from the stack
     * reutrns: the top element or throws exception if emplty
     */
    T pop();
    
    /**
     * displays the top element of the stack, without removing it
     * reutrns: the top element or throws exception if emplty
     */
    T peek();
    
    /**
     * checks if the stack is emplty
     * returns: true if empty, flase if not
     */
    boolean isEmpty();
    
    /**
     * rutrns: int(#elements in stack)
     */
    int size();
}