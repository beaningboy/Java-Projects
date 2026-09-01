public class Testing {
    public static class A{
        public String toString(){
            return "Hello";
        }

        // public boolean equals(A stuff){
        //     return false;
        // }
    }

    public static class B{
        public String toString(){
            return "Gopodbye";
        }
    }

    public static class C{
    }
    public static void main(String[] args){
        A thing = new A();
        B thing2 = new B();
        C thing3 = new C();
        A thing4 = new A();

        System.out.println("thing");
        System.out.println(thing);
        System.out.println(thing2);
        System.out.println(thing3);

        System.out.println(thing.equals(thing4));

    }
}
