import java.util.*;;
public class largestNumber {
    public static int large(int numbers[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
           if(numbers[i]>largest){
                largest=numbers[i];
           }
        }
        return largest;
    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int numbers[]={2,99,8,13,5,78,45,63};
        int largest=large(numbers);
        System.out.println("The Largest number is:"+largest);
    }
}
