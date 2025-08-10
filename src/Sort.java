
/**
 *
 * @author Zachary Adolphsen
 * @version April 19 2024
 *
 */
import java.util.Arrays;

public class Sort {

    /**
     *
     * @param <E>
     * @param data
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void simpleBubbleSort(E[] data, Comparator<E> comp, long startTime, int TIMEOUT) throws IllegalStateException {
        int n = data.length;

        for (int i = 0; i < n; i++) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - startTime > TIMEOUT) {
                throw new IllegalStateException("timeOut");
            }

            for (int j = 0; j < n - 1; j++) {
                if (comp.compare(data[j], data[j + 1]) > 0) {
                    // swap
                    E temp = data[j + 1];
                    data[j + 1] = data[j];
                    data[j] = temp;
                }
            }
        }

    }
    //------------------------------------------------------------

    /**
     *
     * @param <E>
     * @param data
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void enhancedBubbleSort(E[] data, Comparator<E> comp, long startTime, int TIMEOUT) {
        int n = data.length;

        for (int i = 0; i < n; i++) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - startTime > TIMEOUT) {
                throw new IllegalStateException("timeOut");
            }
            boolean sorted = true;
            for (int j = 0; j < data.length - i - 1; j++) {
                if (comp.compare(data[j], data[j + 1]) > 0) {
                    // swap
                    E temp = data[j + 1];
                    data[j + 1] = data[j];
                    data[j] = temp;
                    sorted = false;
                }
            }
            if (sorted) {
                return;
            }
        }

    }
    //------------------------------------------------------------

    /**
     *
     * @param <E>
     * @param data
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void insertionSort(E[] data, Comparator<E> comp, long startTime, int TIMEOUT) {

        for (int i = 1; i < data.length; i++) {

            long currentTime = System.currentTimeMillis();

            if (currentTime - startTime > TIMEOUT) {
                throw new IllegalStateException("timeOut");
            }

            E cur = data[i];
            int j = i;

            while (j > 0 && (comp.compare(data[i - 1], cur) > 0)) {
                data[j] = data[j - 1];
                j--;
            }
            data[j] = cur;
        }

    }
    //-----------------------------------------------------------------

    /**
     * @param data
     * @param size
     * @param comp
     * @return
     */
    public static <E> int indexOfLargestElement(E[] data, int size, Comparator<E> comp) {
        int index = 0;

        for (int i = 0; i < size; i++) {
            if (comp.compare(data[i], data[index]) > 0) {
                index = i;
            }
        }

        return index;
    }
    //----------------------------------------------------------------

    /**
     *
     * @param <E>
     * @param data
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void selectionSort(E[] data, Comparator<E> comp, long startTime, int TIMEOUT) {
        E temp;
        int max;
        for (int i = 0; i < data.length; i++) {
            long currentTime = System.currentTimeMillis();

            if (currentTime - startTime > TIMEOUT) {
                throw new IllegalStateException("timeOut");
            }

            max = indexOfLargestElement(data, data.length - i, comp);
            temp = data[max];
            data[max] = data[data.length - i - 1];
            data[data.length - i - 1] = temp;

        }

    }
    //-----------------------------------------------------------------

    /**
     *
     * @param <E>
     * @param S
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void mergeSort(E[] S, Comparator<E> comp, long startTime, int TIMEOUT) {
        // check
        long currentTime = System.currentTimeMillis();

        if (currentTime - startTime > TIMEOUT) {
            throw new IllegalStateException("timeOut");
        }
        int n = S.length;

        if (n < 2) {
            return;
        }

        int mid = n / 2;
        E[] S1 = Arrays.copyOfRange(S, 0, mid);
        E[] S2 = Arrays.copyOfRange(S, mid, n);

        mergeSort(S1, comp, startTime, TIMEOUT);
        mergeSort(S2, comp, startTime, TIMEOUT);

        merge(S1, S2, S, comp, startTime, TIMEOUT);

    }

//----------------------------------------------------------------
    /**
     *
     * @param <E>
     * @param S1
     * @param S2
     * @param S
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void merge(E[] S1, E[] S2, E[] S, Comparator<E> comp, long startTime, int TIMEOUT) {
        int i = 0, j = 0;
        long currentTime = System.currentTimeMillis();

        if (currentTime - startTime > TIMEOUT) {
            throw new IllegalStateException("timeOut");
        }

        while (i + j < S.length) {
            if (j == S2.length || (i < S1.length && comp.compare(S1[i], S2[j]) < 0)) {
                S[i + j] = S1[i++];
            } else {
                S[i + j] = S2[j++];
            }
        }
    }
    //---------------------------------------------------------------------

    /**
     *
     * @param <E>
     * @param S
     * @param comp
     * @param startTime
     * @param TIMEOUT
     */
    public static <E> void quickSort(Queue<E> S, Comparator<E> comp, long startTime, int TIMEOUT) {

        long currentTime = System.currentTimeMillis();

        if (currentTime - startTime > TIMEOUT) {
            System.out.println("timeOut");
        }

        int n = S.size();
        if (n < 2) {
            return;
        }

        //divide
        E pivot = S.first();
        Queue<E> L = new LinkedQueue<>();
        Queue<E> E = new LinkedQueue<>();
        Queue<E> G = new LinkedQueue<>();

        while (!S.isEmpty()) {
            if (S.first() == null) {
                System.out.println("S size: " + S.size());
            }
            E element = S.dequeue();

            int c = comp.compare(element, pivot);
            if (c < 0) {
                L.enqueue(element);
            } else if (c == 0) {
                E.enqueue(element);
            } else {
                G.enqueue(element);
            }
        }

        //conquer
        quickSort(L, comp, startTime, TIMEOUT);
        quickSort(G, comp, startTime, TIMEOUT);

        //concatenate results
        while (!L.isEmpty()) {
            S.enqueue(L.dequeue());
        }
        while (!E.isEmpty()) {
            S.enqueue(E.dequeue());
        }
        while (!G.isEmpty()) {
            S.enqueue(G.dequeue());
        }

    }

    //--------------------------------------------------------------------
    public static <E> void radixSort(E[] data, Comparator<E> comp1, Comparator<E> comp2, Comparator<E> comp3, Comparator<E> comp4, long startTime, int TIMEOUT) {

        mergeSort(data, comp4, startTime, TIMEOUT);
        mergeSort(data, comp3, startTime, TIMEOUT);
        mergeSort(data, comp2, startTime, TIMEOUT);
        mergeSort(data, comp1, startTime, TIMEOUT);

        radixSort(data, comp1, comp2, comp3, startTime, TIMEOUT);

    }
    //--------------------------------------------------------------------

    public static <E> void radixSort(E[] data, Comparator<E> comp1, Comparator<E> comp2, Comparator<E> comp3, long startTime, int TIMEOUT) {

        mergeSort(data, comp3, startTime, TIMEOUT);
        mergeSort(data, comp2, startTime, TIMEOUT);
        mergeSort(data, comp1, startTime, TIMEOUT);

        radixSort(data, comp1, comp2, startTime, TIMEOUT);
    }
    //--------------------------------------------------------------------

    public static <E> void radixSort(E[] data, Comparator<E> comp1, Comparator<E> comp2, long startTime, int TIMEOUT) {

        mergeSort(data, comp2, startTime, TIMEOUT);
        mergeSort(data, comp1, startTime, TIMEOUT);
    }

}// ----- END OF CLASS -----
