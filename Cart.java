import java.util.Scanner;
public class Cart {
    public static void main(String[]args){
        int size;
        int cart;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Products");
        size=sc.nextInt();
        sc.nextLine();
        String arr[] = new String[size];
        for(int i=0;i<arr.length;i++){
          System.out.println("Enter a Product :");
           arr[i]=sc.nextLine();
        }
           System.out.println("Enter element to remove");
           int index=sc.nextInt();
           if(index>=0 && index<size){
            System.out.println("Removed: "+arr[index]);
           }
           else{
            System.out.println("Invalid syntax");
           
           }
        }

    }       

    

