/*
 Create a utility class named GenericUtils with these public static methods:
1. static <T> void printPair(T first, T second) — prints the two values on one line
separated by | .
2. static <T> T first(List<T> items) — returns the first element. If the list is empty,
throw IllegalArgumentException with a helpful message.
3. static <T extends Comparable<T>> T larger(T first, T second) — returns
the larger value according to compareTo . If they compare as equal, return first .
Demonstrate each method with at least two types where applicable (for example, String and
Integer ).

* @author Abhijit Sinha
 */

import java.util.List;
class GenericUtils<T>
{
    
   
    public static <T> void printPair(T x,T y)
    {
        System.out.println(x.toString() +"|"+y.toString());
    }
    
    static <T> T first(List<T> items)
    {
        
            if(items==null || items.isEmpty())
            {
                throw new IllegalArgumentException("List is emptty-> First item not found");
            }
            return items.get(0);
            //System.out.println("....Item is not present -> List is empty");
       
    }
    
    static <T extends Comparable<T>> T larger(T first, T second)
        {
            
            return second.compareTo(first)>0?second:first;
            
    }
 
}

public class DriverGenericUtils {
    
    public static void main(String[] a)
    {
        GenericUtils.printPair("New", "World");
        GenericUtils.printPair(100,999);
       /* List<String> name=List.
        try 
        {
            
        }
        catch(IllegalArgumentException e)
        {
            e.getMessage();
        }*/
        
        System.out.println(GenericUtils.larger("Ronit", "Ronit"));
        System.out.println(GenericUtils.larger("Ronit", "Roniya"));
        System.out.println(GenericUtils.larger(90,80));
        
        System.out.println(GenericUtils.larger(78,20));
    }
}

/*
I am not able to handle the list operation
*/
*/