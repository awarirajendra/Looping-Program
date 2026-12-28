import java.util.*;
public class SumApp
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int no;
System.out.println("Enter number from keyboard");
no=sc.nextInt();
int sum=0;
int i=1;
while(i<=no)
{
sum=sum+i;
i++;
}
System.out.printf("Sum is %d\n",sum);
}
}