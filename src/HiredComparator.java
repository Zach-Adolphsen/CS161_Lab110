/**
 *
 * @author Zachary Adolphsen
 * @version April 19, 2024
 * 
 */
public class HiredComparator implements Comparator<Employee>{
    
    public int compare(Employee a, Employee b){
        
        int aHired = a.getHired();
        int bHired = b.getHired();
        
        if(aHired < bHired)
            return -1;
        if(aHired == bHired)
            return 0;
        else
            return 1;
        
    }// END OF COMPARE
    
}
