package cdh.company;

import java.util.Random;
import java.util.Scanner;

public class gamerps {
    public static void main(String[] args) {
        Random rm = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rounds");
        int n = sc.nextInt();
//        int i = 0;
        int cp = 0;
        int up = 0;
        for(int i =0;i<n;i++) {
            int rand = rm.nextInt(3);
            System.out.println("enter the number you want:\n0 for rock \n1 for paper \n2 for scissor ");
            int num = sc.nextInt();
            if (rand == 0) {
                System.out.println("rock is my call");
            } else if (rand == 1) {
                System.out.println("papper is my call");
            } else {
                System.out.println("scissor is my call");
            }
            if (rand == 0 && num == 1) {
                System.out.println("you won");
            } else if (rand == 1 && num == 2) {
                System.out.println("you won");
            } else if (rand == 2 && num == 0) {
                System.out.println("you won");
            } else if (rand == num) {
                System.out.println("play again");
            } else {
                System.out.println("you lose");
            }
            if(rand == 0 && num == 1||rand == 1 && num == 2||rand == 2 && num == 0){
                up = up+1;
            } else if (rand == num) {
                up = up + 0;
                cp = cp + 0;
            }
                else{
                    cp = cp + 1;
                }
//            i++;
        }
        System.out.println("your points: "+up);
        System.out.println("my points: "+cp);
        if(up>cp){
            System.out.println("your winner");
        } else if (up==cp) {
            System.out.println("its draw");
        } else {
            System.out.println("i am winner");
        }
    }
}
