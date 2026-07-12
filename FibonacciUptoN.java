import java.util.Scanner;

public class FibonacciUptoN {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int temp;
        int a=0;
        int b=1;

        int count=2;
        System.out.print(a +" "+ b+" ");
        while(count<n+1){

            temp=a;
            a=b;
            b=temp+a;
            System.out.print(b+" ");
            count++;




    }

    }
}
