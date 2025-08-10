/**
 *
 * @author Zachary Adolphsen
 * @version April 19, 2024
 * 
 */
public class DeptComparator implements Comparator<Employee> {
    
    /**
     *
     * @param a
     * @param b
     * @return
     */
    public int compare(Employee a, Employee b){
        
        int aDept = a.getDept();
        int bDept = b.getDept();
        
        if(aDept < bDept)
            return -1;
        if(aDept == bDept)
            return 0;
        else
            return 1;
        
    }// END OF COMPARE

    
}
