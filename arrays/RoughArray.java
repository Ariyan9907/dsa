import java.util.*;
public class RoughArray {
    public static int linear(int numbers[],int key){
        for(int i=0;i<=numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
        
    }

    public static int binary(int numbers[],int key){
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            System.out.println("start:"+start);
            System.out.println("end:"+end);
            System.out.println("mid:"+mid);
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]>key){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        System.out.println("start:"+start);
        System.out.println("end:"+end);
        
        return -1;

    }

    public static void reverse(int numbers[]){
        int start=0,end=numbers.length-1,temp;
        while(start<end){
            temp=numbers[start];
            numbers[start]=numbers[end];
            numbers[end]=temp;
            start++;
            end--;
        }
    }

    public static void kadanesNeg(int numbers[]){
        int curr=numbers[0];
        int max=numbers[0];
        for(int i=1;i<numbers.length;i++){
            curr=Math.max(numbers[i],curr+numbers[i]);
            max=Math.max(curr,max);
        }
        System.out.println(max);
    }
    public static void main(String agrs[]){
        Scanner sc=new Scanner(System.in);
        int numbers[]={-2,-4,5,2,-3,-7,2};
        // System.out.print("Enter the key to search in the Array by binary search:");
        // int key=sc.nextInt();
        // int idx=binary(numbers, key);
        // if(idx==-1){
        //     System.out.println();
        //     System.out.println("The key is not found");
        // }
        // else{
        //     System.out.println("The key is found at index:"+idx);
        // }
        // reverse(numbers);
        // for(int i=0;i<numbers.length;i++){
        //     System.out.print(numbers[i]+" ");
        // }
        kadanesNeg(numbers);

    }
}
