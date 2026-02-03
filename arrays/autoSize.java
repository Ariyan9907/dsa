import java.util.*;
public class autoSize {
    public static void update(int marks[]){
        for(int i=0;i<marks.length;i++){
            marks[i]+=1;
        }
    }

    public static void print(int marks[]){
         for(int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }
    }
    public static void main(String args[]) {
        Scanner sc= new Scanner(System.in);
        int marks[]={95,96,98};
        update(marks);
        print(marks);//the array follow call by reference so the updated marks of array are printed
        

    }
}
