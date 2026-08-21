
import java.util.Scanner;

public class sw {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),ch=sc.nextInt();
        switch(ch){
            case 1:
                ch=1;
                System.out.println("sum is "+(a+b));
                break;
            case 2:
                ch=2;
                System.out.println("difference is "+(a-b));
                break;
            case 3:
                ch=3;
                System.out.println("product is "+(a*b));
                break;
            case 4:
                ch=4;
                System.out.println("division is "+(a/b));
                break;
            case 5:
                ch=5;
                System.out.println("remainder is "+(a%b));
                break;
            default:
                System.out.println("invalid");
                break;
        }
    }
    
}
