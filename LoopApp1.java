import java.util.*;
public class LoopApp1
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter number from keyboard");
int no=sc.nextInt();
int i=1;
int sum=0;
while(i<=10)
{
System.out.printf("%d+%d\t",no,sum);
sum=sum+no;
System.out.printf("=%d\n",sum);
i++;
}
}
}