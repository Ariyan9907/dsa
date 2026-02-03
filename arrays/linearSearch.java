import java.util.*;
public class linearSearch {

    public static int search(int numbers[],int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
               return i;
            }
        }
        return -1;

    }
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int numbers[]={2,4,6,8,10,12,14,16};
        System.out.print("Enter key to Search by linear Search:");
        int key=sc.nextInt();
        int idx=search(numbers,key);
       
        if(idx==-1){
            System.out.println("key Not Found");
        }
        else{
             System.out.println("The number is found at the index:"+idx+" By linear search");
        }
    }
}

// import java.util.*;
// public class linearSearch{
//     public static int search(String fruits[],String key){
//         for(int i=0;i<fruits.length;i++){
//             if(fruits[i].equals(key)){
//                 return i;
//             }
//         }
//         return -1;

//     }
//     public static void main(String args[]) {
//         Scanner sc=new Scanner(System.in);
//         String fruits[]={"apple","banana","mango","kiwi","cherry"};
//         System.out.println("enter the key:");
//         String key=sc.next();

//         int idx=search(fruits,key);
       
//         if(idx==-1){
//             System.out.println("key Not Found");
//         }
//         else{
//              System.out.println("The number is found at the index:"+idx+" By linear search");
//         }
//     }
// }