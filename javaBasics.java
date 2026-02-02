import java.util.*;

public class javaBasics {

    public static int fact(int n){
        int res=1;
       for(int i=1;i<=n;i++){
            res=res*i;
       }
       return res;
    }

    public static int binomCoff(int n,int r){
        int nFact=fact(n);
        int rFact=fact(r);
        int nrFact=fact(n-r);

        return (nFact/(rFact*nrFact));

    }

    public static int mul(int a,int b){
        return a*b;
    }

     public static float mul(float a,float b){
        return a*b;
    }

    public static double mul(double a,double b){
        return a*b;
    }

    public static int mul(int a,int b,int c){
        return a*b*c;
    }

    public static boolean isPrime(int n){
        if(n==2){
            return true;
        }

            for(int i=2;i<=Math.sqrt(n);i++){
                if((n%i)==0){
                    return false;
                }
            }
            return true;
    }

    public static int primes(int n){
        for(int i=2;i<=n;i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
            
        }
        return 0;
    }


    public static int BtoD(int n){
        int i=0;
        int val;
        int res=0;
        while (n>0) {
            val=n%10;
            res+=val*Math.pow(2, i);
            i++;
            n=n/10;
        }
        return res; 
    }

    public static int DtoB(int n){
        int bin=0;
        int pow=0;
        int val;

        while(n>0){
            val=n%2;
            bin+=val*((int) Math.pow(10,pow));
            pow++;
            n=n/2;
        }
        return bin;

    }

    public static void hollowRec(int m,int n){
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(i==1||i==m||j==n||j==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void invertPyra(int n){
        for(int i=n;i>=1;i--){
            for(int j=1;j<=n;j++){
                if(i==j){
                    for(int k=j;k<=n;k++){
                        System.out.print("*");
                    }
                    
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }


    }


    public static void anotherInvert(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            

           
            System.out.println();
        }
    }

    public static void number(int n){
        int k=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(k);
                k++;
            }
            k=1;
            System.out.println();
        }
    }

    public static void triagle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                }
                else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }

    public static void butterFly(int n){
        for(int i=1;i<=n;i++){
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }

        for(int i=n;i>=1;i--){
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }

    }

    public static void Solidrhombus(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void hollowrhombus(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++){
                if(i==1||i==n||j==1||j==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamond(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=2;j<=i;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }

         for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=2;j<=i;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
    
    public static void anotherDiamond(int n){
         for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
           
            
            System.out.println();
        }

         for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }

    public static void pyramidNum(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

       pyramidNum(4);

      
      

        
    }
}