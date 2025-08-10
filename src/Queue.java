/**
 *
 * @author Zachary Adolphsen
 * @version February 15, 2024
 */


public interface Queue<E> {
    
    int size();
    
    boolean isEmpty();
    
    void enqueue(E e);
    
    E first();
    
    E dequeue();
}
