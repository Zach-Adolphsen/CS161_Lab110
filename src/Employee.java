/**
 *
 * @author Zachary Adolphsen
 * @version April 19 2024
 * 
 */

import java.util.Random;

public class Employee {
    private int id;
    private String name;
    private int dept;
    private int hired;
    
    public Random rand = new Random();
    
    public Employee(){
        id = rand.nextInt(99999999);
        
        int length = rand.nextInt(6) + 5;
        
        for(int i = 0; i <= length; i++){
            name += (char) (rand.nextInt(26) + 'a');
        }
        
        dept = rand.nextInt(1, 6);
        hired = rand.nextInt(2008, 2019);       
    }
    
    public int getid(){ return id; }
    
    public String getName(){ return name; }
    
    public int getDept() { return dept; }
    
    public int getHired(){ return hired; }
    
    
} // ----- END OF EMPLOYEE CLASS -----
