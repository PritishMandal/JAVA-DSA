package practice;

import java.util.*;
public class lightbill {
    public static void main(String[] args) {
        int bill = 0;
        try (Scanner sc = new Scanner(System.in)) {
            int units = sc.nextInt();
            
            if(units <= 100){
                bill = units * 2;
            } else if (units <= 200){
                bill = (100 * 2) + ((units - 100)*3) ;
            } else {
                bill =( 100 * 2) + ( 100 * 3) + ((units-200)*5);
            }
            
            System.out.println("bill : " + bill);
        }
    }
      
}
