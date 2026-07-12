import java.util.Scanner;

public class palindrome
{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String name=in.next();
        int len=name.length();
        int i=0;
        int j=len-1;
        while (i < len) {
            if (name.charAt(i) == name.charAt(j)) {
                i++;
                j--;
            } else {
                System.out.println("It's not a palindrome");
                return;
            }
        }
        System.out.println("It's a palindrome");
    }
            }




