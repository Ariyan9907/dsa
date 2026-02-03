import java.util.*;
public class binarySearch {
    public static int search(int numbers[],int key){
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            System.out.println(mid);
            if(numbers[mid]==key){
                return mid;//key found
            }
            if(numbers[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static void main(String args[]) {
        Scanner sc= new Scanner(System.in);
        int numbers[]={2,4,6,8,10,12,14,16};
        System.out.print("Enter The key to Search by binary Search:");
        int key=sc.nextInt();
        System.out.println("The number is found at index:"+search(numbers,key));
        
    }
}
