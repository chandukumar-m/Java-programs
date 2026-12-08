import java.util.Scanner;

public class Demo {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        for(int i=0;i<n-1;i++){
            for(int j=i;j<=n-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
       }
    }
