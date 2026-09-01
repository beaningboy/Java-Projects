public class inter{
    public static int fib(int value){
        if(value == 1){
            return 1;
        }
        return value * fib(value - 1);
    }

    public static void main(String[] args){
        System.out.println(fib(5));
    }
}
