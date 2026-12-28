import java.util.*;
public class CountDigitApp
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter number from keyboard");
int no=sc.nextInt();
int count=0;
while(no!=0)
{
no=no/10;
++count;
}
System.out.println("Number of digit is"+count);
}
}