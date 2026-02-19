public class Nil implements ImmutableList {
    public Nil(){}

    //returns length of Nil node (always 0)
    public int length(){
        return 0;
    }

    //returns sum off all elements in Nil (always 0)
    public int sum(){
        return 0;
    }
    
    //if appending a nil node, returns the other node
    //if appending a cons node, returns that node
    public ImmutableList append(final ImmutableList other){
        return other;
    }

    //true if Nil node contains given value, false otherwise (always false?)
    public boolean contains(final int value){
        return false;
    }

    public boolean equals(final Object other) {
        return other instanceof Nil;
    } // equals
    
    public String toString() {
        return "Nil";
    } // toString

    public int hashCode() {
        return 0;
    } // hashCode
} // Nil
    