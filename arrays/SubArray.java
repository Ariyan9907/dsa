public class SubArray {
    public static void printSubArr(int numbers[]){
        int total=0;
        int max=0;
        for(int i=0;i<numbers.length;i++){
            for(int j=i;j<numbers.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(numbers[k]+" ");
                    total+=numbers[k];
                   
                }
                System.out.println("Total sum:"+total);
                if(total>max){
                    max=total;
                }
                total=0;
                
                System.out.println();
            }
        }
        System.out.println("Max total is:"+max);
    }
    public static void main(String args[]) {
        int numbers[]={2,4,6,8,10,12};
        printSubArr(numbers);
        
    }
}
