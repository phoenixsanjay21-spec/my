import java.util.Scanner;

public class resturarent{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("WELCOME TO OUR RESTURANT");
        System.out.println("what would u like to have?\n 1.Pizza\n2.Burger\n3.Coffee");
        System.out.print("enter the choice:");
        String food=sc.next();
        System.out.print("enter the size/Veg or Chicken:");
        String size=sc.next();
        
        switch(food){
                case "Pizza":
                    System.out.println("Pizza");
                    switch(size){
                    case "Large":
                       System.out.println("large Rs.320");
                       break;
                    case "Medium":
                       System.out.println("medium Rs.160");
                       break;
                    case "Small":
                       System.out.println("small Rs.80");
                       break;
                    default:
                        System.out.println("invalid");
                        break;
                    }
                    break;
                case "Burger":
                    System.out.println("Burger");
                switch(size){
                    case "Veg":
                       System.out.println("you ordered Veg\nRs:120");
                       break;
                    case "Chicken":
                       System.out.println("ypu ordered Chicken\nRs:180");
                       break;
                    default:
                        System.out.println("invalid");
                        break;
                    }
                    break;
                case "coffee":
                    System.out.println("Coffee");
                    switch(size){
                        case "Regular":
                       System.out.println("Regular Rs.160");
                       break;
                    case "Large":
                       System.out.println("Large Rs.320");
                       break;
                    default:
                        System.out.println("invalid");
                        break;
                    }
        }
        String[] a={"Table1","Table2","Table3"};
        a[0]="5 members";
        a[1]="7 members";
        a[2]="0 members";
        System.out.println("People in Table 1:"+a[0]);
        System.out.println("People in Table 2:"+a[1]);
        System.out.println("People in Table 3:"+a[2]);
        a[0]="Food order:coffee large,burger chicken";
        a[1]="Food order:coffee small";
        a[2]="Vacant";
        System.out.println("Food in Table 1:"+a[0]);
        System.out.println("Food in Table 2:"+a[1]);
        System.out.println("Food in Table 3:"+a[2]);

    }
}


                    

                
                