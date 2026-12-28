import java.util.*;
public class LoopApp
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter number from keyboard");
int no=sc.nextInt();
int i=1;
while(i<=10)
{
System.out.printf("%d X %d=%d\n",no,i,no*i);
i++;
}
}
}
