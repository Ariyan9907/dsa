public class ReverseArray {
    public static void reverse(int numbers[]){
        int start=0,end=numbers.length-1,temp,count=0;
        while(start<end){
            temp=numbers[start];
            numbers[start]=numbers[end];
            numbers[end]=temp;
            start++;
            end--;
            System.out.println("count:"+count);
        }
    }
    public static void main(String args[]) {
        int numbers[]={2,4,6,8,10,12};
        reverse(numbers);
       
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+" ");
        }
    }
}
