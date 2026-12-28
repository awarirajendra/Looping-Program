import java.util.*;
public class FactApp
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int no,f=1;
System.out.println("Enter number from Keyboard");
no=sc.nextInt();
while(no!=0)
{
f=f*no;
--no;
}
System.out.println("Factorial is "+f);
}
}