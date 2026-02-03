import java.util.*;
public class predefined {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int marks[]=new int[50];
        int total=0;
        int percentage;
        for(int i=0;i<=2;i++){
            System.out.println("enter the marks of subject "+(i+1)+":");
            marks[i]=sc.nextInt();
        }
        for(int i=0;i<3;i++){
            total+=marks[i];
        }
        percentage=(total/3);
        System.out.println("The total marks are:"+total);
        System.out.println("The total percentage is:"+percentage);
        System.out.println("array length:"+marks.length);
    }
}
