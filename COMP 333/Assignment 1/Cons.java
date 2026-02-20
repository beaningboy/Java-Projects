public class Cons implements ImmutableList {
    // ---BEGIN INSTANCE VARIABLES---
    public final int head;
    public final ImmutableList tail;
    // ---END INSTANCE VARIABLES---

    public Cons(final int head, final ImmutableList tail) {
        this.head = head;
        this.tail = tail;
    } // Cons

    //returns the length of the immutable list
    public int length(){
        return 1 + tail.length();
    }

    //returns the sum off all elements in list
    public int sum(){
        return head + tail.sum();
    }

    // joins two immutable lists and returns the head of the new list
    public ImmutableList append(final ImmutableList other){
        Cons NewList = new Cons(this.head, tail.append(other));
        return NewList;
    }

    //returns true if the current list contains given value, false otherwise
    public boolean contains(final int value){
        return head == value || tail.contains(value);
    }

    public boolean equals(final Object other) {
        if (other instanceof Cons) {
            final Cons otherCons = (Cons)other;
            return head == otherCons.head && tail.equals(otherCons.tail);
        } else {
            return false;
        }
    } // equals
    
    public String toString() {
        return "Cons(" + head + ", " + tail.toString() + ")";
    } // toString

    public int hashCode() {
        return sum();
    } // hashCode
} // Cons