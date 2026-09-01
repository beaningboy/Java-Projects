public class data{
        //instance variables
        public static String blank = "word";
        public static Double num = Double.parseDouble(blank);

        //methods
        static void printValue(){
            System.out.println(num);
        }

        public static void main(String[] args){
            printValue();
        }
    }