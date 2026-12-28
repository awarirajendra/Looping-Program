import java.util.*;
public class PowApp
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter base and index");
int b=sc.nextInt();
int ind=sc.nextInt();
int p=1;
while(ind!=0)
{
p=p*b;
--ind;
}
System.out.println("Power is"+p);
}
}