/*
 Scenario

A small campus library wants a reusable container for items of different types. You will build a generic
Box<T> and a few utility methods that work with boxes and lists.

Part A — Create a generic Box<T> (35 points)

Create a class named Box<T> with the following behavior:
1. Store one value of type T .
2. Provide a constructor that accepts the initial value.
3. Provide get() to return the stored value and set(T value) to replace it.
4. Provide isEmpty() that returns true when the box contains null , and false otherwise.
5. Override toString() to return Box[ followed by the value and ] . For example, a box
containing "notebook" should print Box[notebook] .
In a Main class, demonstrate Box<String> and Box<Integer> . Show retrieving values without
casts, updating a value, and checking an empty box.
 * @author Abhijit Sinha
 */



class Box<T>
{
    T item;
    
    public Box()
    {
        item=null;
        System.out.println("Container is empty");
    }
    public Box(T item)
    {
        this.item=item;
    }
    
    public T get()
    {
        return item;
    }
    
    public void set(T x)
    {
        item=x;
    }
    public boolean isEmpty()
    {
        if(item==null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    public String toString()
    {
        return new String("Box["+item+"]");
    }
}


public class DriverBox {
    
    public static void main(String[] a)
    {
        Box b1=new Box<String>("Pencil");
        Box b2=new Box<String>();
        Box b3=new Box<Integer>(100);
        Box b4=null;
        
        System.out.println(b1);
        System.out.println(b3);
        System.out.println(b2);
        if(b2.isEmpty())
        {
            b4=new Box<Double>(111.999);
            b2.set("Notebook");
            
        }
        else
            System.out.println(111);
        System.out.println(b1.get());
        System.out.println(b2.get());
        System.out.println(b3.get());
        System.out.println(b4);
    }
    
}
