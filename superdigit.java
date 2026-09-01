public class superdigit {
    public static int superDigit(String k, int n){
        if(k.length() == 1){
            return Integer.parseInt(k);
        }
    

    int sum = 0;
    for(int i = 0; i < n; i++){
        for(int j = 0; j < k.length(); j++){
            sum += k.charAt(j) - '0';
        }
    }

    String finalSum = String.valueOf(sum);
    return superDigit(finalSum, 1);
}

    public static void main(String[] args){
        System.out.println(superDigit("45", 3));
    }
}