public class Prefix {

    public static void optimized(int numbers[]){
        int prefix[]=new int[numbers.length];
        int max=0,cur=0;
        prefix[0]=numbers[0];
        for(int i=1;i<numbers.length;i++){
            prefix[i]=prefix[i-1]+numbers[i];
        }
        for(int i=0;i<prefix.length;i++){
            for(int j=i;j<prefix.length;j++){
                cur = (i == 0) ? prefix[j] : prefix[j] - prefix[i - 1];
                if(cur>max){
                    max=cur;
                }

            }
        }
        System.out.println(max);
    }
    public static void main(String args[]) {
        int numbers[]={-1,-3,6,-1,3};
        optimized(numbers);
        
    }
    
}
