
import java.util.Scanner;

class Postive_or_Negative {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n==0){
            System.out.print("Zero");
        }else if(n<0){
            System.out.print("Negative");
        }else{
            System.out.print("Positive");
        }
       
    }
}
