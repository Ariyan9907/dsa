import java.util.*;
public class Kadanes {

    public static void optimised(int numbers[]){
        int max=Integer.MIN_VALUE;
        int curr=0;
        for(int i=0;i<numbers.length;i++){
            curr+=numbers[i];
            if(curr<0){
                curr=0;
            }
            max=Math.max(curr,max);
        }
        System.out.println(max);
    }
    public static void main(String args[]) {
        int numbers[]={-2,-4,5,2,-3,-7,2};
        optimised(numbers);
    }
}
