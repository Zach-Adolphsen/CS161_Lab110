
/**
 *
 * @author Zachary Adolphsen
 * @version April 19, 2024
 *
 */
public class Client {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        int[] values = {1000, 10000, 100000, 1000000, 10_000_000, 100_000_000};
        String[][] table = new String[7][10];

        table[0][0] = "N";
        table[0][1] = "create";
        table[0][2] = "copy";
        table[0][3] = "mergeSort";
        table[0][4] = "quickSort";
        table[0][5] = "sBubbleSort";
        table[0][6] = "eBubbleSort";
        table[0][7] = "insertionSort";
        table[0][8] = "selectionSort";
        table[0][9] = "radixSort";

        NameComparator nameComp = new NameComparator();
        DeptComparator deptComp = new DeptComparator();
        IdComparator idComp = new IdComparator();
        HiredComparator hiredComp = new HiredComparator();

        final int TIMEOUT = 60000;

        for (int i = 1; i < 7; i++) {
            int n = values[i - 1];

            //column 0
            table[i][0] = String.format("%,d", n);

            long startTime, endTime, totalTime;
            Employee[] emp1 = null;

            //create
            try {
                startTime = System.currentTimeMillis();
                emp1 = generateEmployees(n, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][1] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                System.out.println("CREATE TIMED OUT");
                System.out.println("timeOut");
                table[i][1] = "timeOut";
                table[i][2] = "timeOut";
                table[i][3] = "timeOut";
                table[i][4] = "timeOut";
                table[i][5] = "timeOut";
                table[i][6] = "timeOut";
                table[i][7] = "timeOut";
                table[i][8] = "timeOut";
                table[i][9] = "timeOut";
                continue;
            } catch (OutOfMemoryError e) {
                emp1 = null;
                System.out.println("OutOfMemory");
                table[i][1] = "OutOfMemory";
                table[i][2] = "OutOfMemory";
                table[i][3] = "OutOfMemory";
                table[i][4] = "OutOfMemory";
                table[i][5] = "OutOfMemory";
                table[i][6] = "OutOfMemory";
                table[i][7] = "OutOfMemory";
                table[i][8] = "OutOfMemory";
                table[i][9] = "OutOfMemory";
                continue;
            }

            Employee[] arrE = null;
            //copy
            try {
                startTime = System.currentTimeMillis();
                arrE = copyEmployees(emp1, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][2] = String.format("%,d", totalTime);
            } catch (Exception ise) {
                table[i][2] = "timeOut";
                table[i][3] = "timeOut";
                table[i][4] = "timeOut";
                table[i][5] = "timeOut";
                table[i][6] = "timeOut";
                table[i][7] = "timeOut";
                table[i][8] = "timeOut";
                table[i][9] = "timeOut";
                continue;
            } catch (OutOfMemoryError e) {
                arrE = null;
                System.out.println("OutOfMemory");
                table[i][2] = "OutOfMemory";
                table[i][3] = "OutOfMemory";
                table[i][4] = "OutOfMemory";
                table[i][5] = "OutOfMemory";
                table[i][6] = "OutOfMemory";
                table[i][7] = "OutOfMemory";
                table[i][8] = "OutOfMemory";
                table[i][9] = "OutOfMemory";
                continue;
            }

            try {
                //name using mergeSort
                startTime = System.currentTimeMillis();
                Sort.mergeSort(arrE, nameComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][3] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][3] = "timeOut";
            }

            //dept using quickSort
            try {
                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                Queue<Employee> arrQueue = new LinkedQueue<>();
                
                for (int j = 0; j < n; j++) {
                    
                    arrQueue.enqueue(arrE[j]);
                }
                startTime = System.currentTimeMillis();
                Sort.quickSort(arrQueue, deptComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][4] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][4] = "timeOut";
            }

            //id using simpleBubbleSort
            try {

                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                startTime = System.currentTimeMillis();
                Sort.simpleBubbleSort(arrE, deptComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][5] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][5] = "timeOut";
            }

            //hired using enhancedBubbleSort
            try {

                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                startTime = System.currentTimeMillis();
                Sort.enhancedBubbleSort(arrE, deptComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][6] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][6] = "timeOut";
            }

            //name using insertion sort
            try {

                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                startTime = System.currentTimeMillis();
                Sort.insertionSort(arrE, nameComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][7] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][7] = "timeOut";
            }

            //id using selection sort
            try {

                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                startTime = System.currentTimeMillis();
                Sort.selectionSort(arrE, idComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][8] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][8] = "timeOut";
            }

            //array using radix sort(dept --> hired --> name)
            try {

                arrE = copyEmployees(emp1, System.currentTimeMillis(), TIMEOUT);
                startTime = System.currentTimeMillis();
                Sort.radixSort(arrE, nameComp, hiredComp, deptComp, startTime, TIMEOUT);
                endTime = System.currentTimeMillis();
                totalTime = endTime - startTime;
                table[i][9] = String.format("%,d", totalTime);
            } catch (IllegalStateException ise) {
                table[i][9] = "timeOut";
            }

        }

        createTable(table);

    }

    /**
     *
     * @param n
     * @param startTime
     * @param TIMEOUT
     * @return
     */
    public static Employee[] generateEmployees(int n, long startTime, int TIMEOUT) {
        Employee[] data = new Employee[n];

        for (int i = 0; i < n; i++) {

            if (System.currentTimeMillis() - startTime > TIMEOUT) {
                throw new IllegalStateException("timeOut");
            }

            data[i] = new Employee();
        }
        return data;
    }

    /**
     *
     * @param data
     * @param startTime
     * @param TIMEOUT
     * @return
     */
    public static Employee[] copyEmployees(Employee[] data, long startTime, int TIMEOUT) {
        Employee[] copy = new Employee[data.length];
        if (System.currentTimeMillis() - startTime > TIMEOUT) {
            throw new IllegalStateException("timeOut");
        }

        for (int i = 0; i < copy.length; i++) {
            copy[i] = data[i];
        }
        return copy;
    }

    /**
     *
     * @param data
     */
    private static void createTable(String[][] data) { // creates the ASCII table

        int[] colWidths = new int[data[0].length];

        for (int col = 0; col < colWidths.length; col++) { // loops through each column and finds the widest value and setes the whole column width to that specified value
            for (String[] data1 : data) {
                String temp = data1[col];
                if (temp.length() > colWidths[col]) {
                    colWidths[col] = temp.length();
                }
            }
        }

        String rowlines = "+";
        for (int col = 0; col < colWidths.length; col++) {
            for (int i = 0; i < colWidths[col] + 4; i++) {
                rowlines += "-";
            }
            rowlines += "+";
        }

        String[] formatters = new String[colWidths.length];
        for (int i = 0; i < colWidths.length; i++) {
            formatters[i] = "|  %" + colWidths[i] + "s  ";
        }

        for (String[] data1 : data) {
            System.out.println(rowlines);
            for (int col = 0; col < colWidths.length; col++) {
                System.out.printf(formatters[col], data1[col]);
            }
            System.out.println("|");
        }
        System.out.println(rowlines);

    }

}//----------------------------------------------------------------------------
