import java.util.Scanner;

public class Example{
    public static void main(String[] args){
      System.out.println("enter a ");
      Scanner sc = new Scanner(System.in);
      int a=sc.nextInt();
       System.out.println("enter b ");
       int b = sc.nextInt();

       int sum=a+b;
       int mul=a*b;
       double div=a/b;

       System.out.println("sum of "+ a +"+"+ b +" = "+ sum);
        System.out.println("multipation of "+ a +" * "+ b +" = "+ mul);
         System.out.println("division of "+ a +"/"+ b +" = "+ div);

    }
}