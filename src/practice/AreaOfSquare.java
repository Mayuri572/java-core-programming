package practice;

import java.util.*;

public class AreaOfSquare {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Side of Square: ");
        float side = sc.nextFloat();

        float area = (side * side);
        System.out.print("The Area of Square:" + area);


    }
}
