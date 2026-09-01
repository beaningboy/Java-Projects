public class Calculator {
    static int add(int addend, int toAdd){
        if(toAdd == 0){
            return (addend);
        }
        return add(addend + 1, toAdd - 1);
    }

    static int subtract(){
        return 0;
    }

    public static void main(String[] args){
        System.out.println(add(20, 5));
    }
}
