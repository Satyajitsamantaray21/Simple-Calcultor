import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("!...Welcome...!\n===============");
        String str;
        boolean flag=false;
         do{
             System.out.println("1.Addition\n2.Substraction\n3.Multiplication\n4.Division\n5.Modulus");
             System.out.print("Enter Your Choice: ");
             int n=sc.nextInt();
             if(n>=1&&n<=5){
                 System.out.print("Enter 1st number: ");
                 int i= sc.nextInt();

                 System.out.print("Enter 2nd number: ");
                 int j=sc.nextInt();
                 float res=(float)i/(float)j;

                 if(n==1){
                     System.out.println("Addition of "+i+" and "+j+" is "+(i+j));
                 }else if(n==2){
                     System.out.println("Substraction of "+i+" and "+j+" is "+(i-j));
                 }else if(n==3){
                     System.out.println("Multiplication of "+i+" and "+j+" is "+(i*j));
                 }else if(n==4){
                     if(j==0){
                         System.out.println("Division of Zero is not allowed");
                     }else {
                         System.out.println("Division of " + i + " and " + j + " is " + res);
                     }
                 }else if(n==5){
                     System.out.println("Modulus of "+i+" and "+j+" is "+(i%j));
                 }
             }else{
                 System.out.println("Please enter a Valid Coice !");
             }
             System.out.println("You want to do more Operation:(yes/no)?");

              String s;
              boolean b=false;
              do {
                  str=sc.next();
                  if (str.equals("YES") || str.equals("yes") || str.equals("Yes")) {
                      flag = true;
                      break;

                  } else if (str.equals("NO") || str.equals("No") || str.equals("no")) {
                      flag = false;
                      break;

                  } else {
                      System.out.println("Invalid Input please enter (Yes/no)");
                      b=true;

                  }
              }while(b);
         }while(flag);
        System.out.println("!...Thank You...!");
        sc.close();
        }
    }
