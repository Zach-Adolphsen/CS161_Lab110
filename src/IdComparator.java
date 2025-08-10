/**
 *
 * @author Zachary Adolphsen
 * @version April 19, 2024
 * 
 */

public class IdComparator implements Comparator<Employee> {
    
    public int compare(Employee a, Employee b){
        
        int aId = a.getid();
        int bId = b.getid();
        
        if(aId < bId)
            return -1;
        if(aId == bId)
            return 0;
        else
            return 1;
        
    }// END OF COMPARE

}
