import java.util.Scanner;

public class Last10{

    public static void print10(){
        int[] list = new int[10];
        int x;
        int counter = 0;

        Scanner inf = new Scanner(System.in);
        x = inf.nextInt();

        while(x != -1){

            list[counter%10] = x;
            counter++;
            x = inf.nextInt();

        }
        inf.close();

        if (counter < 10){
            for(int i =0; i< counter; i++){
                System.out.print(list[i] + " ");
            }
        }
        else{
            for (int i = 0; i < 10;i++){
                System.out.print(list[(counter) % 10] + " ");
                counter++;
        }
    }
    }
    public static void main(String[] args){
        print10();
    }
    
}
