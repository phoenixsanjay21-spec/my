import java.util.Scanner;

public class rr {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int dept=sc.nextInt();
        int y=sc.nextInt();
        switch(dept){
                case 1:
                    System.out.println("CSE depatment");
                    switch(y){
                    case 1:
                       System.out.println("1st year");
                       break;
                    case 2:
                       System.out.println("2st year");
                       break;
                    case 3:
                       System.out.println("3st year");
                       break;
                    case 4:
                       System.out.println("4st year");
                       break;
                    default:
                        System.out.println("invalid");
                        break;
                    }
                    break;
                case 2:
                    System.out.println("ECE depatment");
                switch(y){
                    case 1:
                       System.out.println("1st year");
                       break;
                    case 2:
                       System.out.println("2st year");
                       break;
                    case 3:
                       System.out.println("3st year");
                       break;
                    case 4:
                       System.out.println("4st year");
                       break;
                    default:
                        System.out.println("invalid");
                        break;
                    }
                    break;
        }
    }
}


                    

                
                