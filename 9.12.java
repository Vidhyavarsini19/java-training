https://meet.google.com/ixh-ddzh-wfz?pli=1          (meet)
https://www.ssec.wisc.edu/~tomw/java/unicode.html#x0C00 (unicode)
https://unicode.org/emoji/charts/full-emoji-list.html (emoji)

// leet code 1
class Solution {
    public int countOdds(int low, int high) {
        return (high +1)/2-low/2;
        
    }
}
//amstrong number list
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        for(int i =10;i<=10000;i++)
            {
                int temp=i,dig=0,sum=0;
                for(int j=temp;j>0;j=j/10)
                     {dig++;}
                temp=i;
                
                for(int k=temp;k>0;k=k/10)
                    {
                        int digit=k%10;
                        int pow=1;

                        for(int m=1;m<=dig;m++)
                          { pow=pow*digit;}
                           sum=sum+pow;
                    }
                     if(sum==i)
                       System.out.println(i +"");
            }
    } }
// ascii value using char i 
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        for(int i =0;i<=255;i++)
            {
               System.out.print((char) i+"");
            }
    } }

//emoji character chat
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
            {
               System.out.print("\uD83D\uDE00");
            }
    } }


//leet code
class Solution {
    public int addDigits(int num) {
        while(num>=10)
        {
            int sum=0;
            while(num>0)
            {
                sum=sum+(num%10);
                num=num/10;
            }
            num=sum;
        }
        return num;
        
    }
}
//LEET CODE

class Solution{
    public double myPow(double x,int n){
        long exp=n;
        if(exp<0)
        {
            x=1/x;
            exp=-exp;
        }
        double res=1;
        while(exp>0)
            {
                if(exp%2==1)
                {res=res*x; }
                x*=x;
                exp=exp/2;
            }
        return res;
    }
}
class Main {
    public static void main(String args[]) {

        Solution s = new Solution();

        double res = s.myPow(2.10000, 3);
        System.out.println(res);

        res = s.myPow(2.00000, -2);
        System.out.println(res);
    }
}


1342 – Number of Steps to Reduce a Number to Zero (Easy)

Constraints:

0 <= num <= 106

class Solution {
    public int numberOfSteps(int num) {
         int cnt=0;
        for(;num>0;cnt++)
        {
            if(num%2==0)
               num=num/2;
            else
               num=num-1;
        }
        return cnt;
    }
}    


//leet code
class Solution {
    public int countDigits(int num) {
        int cnt=0;
        for(int t=num;t>0;t=t/10)
        {
            int digit=t%10;
            if(num%digit==0)
            cnt++;
        }
        return cnt;
    }
}

//call by references 
class Swap {
    int a;
    int b;
    void method() {
        int temp = a;
        a = b;
        b = temp;
    }
}

public class Main {
    public static void main(String[] args) {
        Swap s = new Swap();

        s.a=10;
        s.b=20;

        s.method();

        System.out.println("a is : " + s.a);
        System.out.println("b is : " + s.b);
    }
}

// call by value 
class Swap {
    void method(int a,int b) {
        int temp = a;
        a = b;
        b = temp;
    }
}

public class Main {
    public static void main(String[] args) {
        Swap s = new Swap();

        int a = 10;
        int b = 5;

        s.method(a, b);

        System.out.println("a is : " + a);
        System.out.println("b is : " + b);
    }
}

//number pattern

import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();

        for(int i=1;i<=n
o;i++){
            for(int j=1;j<+i;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}

// 1 22 33
import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();

        for(int i=1;i<=no;i++){
            for(int j=1;j<=i;j++){
                System.out.print( i + " ");
            }
            System.out.println();
        }
    }
}
//* pattern
import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();

        for(int i=1;i<=no;i++){
            for(int j=1;j<=i;j++){
                System.out.print(  " * ");
            }
            System.out.println();
        }
    }
}

//


1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 
import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();
        int a = 1;
        for(int i=1;i<=no;i++){
            for(int j=1;j<=i;j++){
                System.out.print( a++ + " ");
            }
            System.out.println();
        }
    }
}
//  1 
      1 2 
     1 2 3 
    1 2 3 4 
   1 2 3 4 5 
  1 2 3 4 5 6 
 1 2 3 4 5 6 7 
import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt(); 
        
        for(int i=1;i<=no;i++){
            for(int s = i;s<=no;s++){
             System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
    }
}
//   1 
      1 2 
     1 2 3 
    1 2 3 4 
   1 2 3 4 5 
  1 2 3 4 5 6 
 1 2 3 4 5 6 7 
  1 2 3 4 5 6 
   1 2 3 4 5 
    1 2 3 4 
     1 2 3 
      1 2 
       1 
import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt(); 
        
        for(int i=1;i<no;i++){
            for(int s = i;s<=no;s++){
             System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
         for(int i=no;i>=1;i--){
            for(int s = i;s<=no;s++){
             System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
    }
}
//5
1 
1 2 
1 2 3 
1 2 3 4 
1 2 3 4 5 
1 2 3 4 
1 2 3 
1 2 
1 

import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt(); 
        
        for(int i=1;i<no;i++){
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
         for(int i=no;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
    }
}
//6
 1 2 3 4 5 6 
  1 2 3 4 5 
   1 2 3 4 
    1 2 3 
     1 2 
      1 
      1 
     1 2 
    1 2 3 
   1 2 3 4 
  1 2 3 4 5 




import java.util.Scanner;
class prg1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt(); 
             for(int i=no;i>1;i--){
            for(int s = i;s<=no;s++){
             System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
        for(int i=1;i=<no;i++){
            for(int s = i;s<=no;s++){
             System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print( j + " ");
            }
            System.out.println();
        }
    }
}








import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int j = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

       
        while (j < n) {
            arr[j] = 0;
            j++;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}