package task4;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int password = 1243;

        int n = scanner.nextInt();



        LocalTime localTime = LocalTime.now();

        while(n != password && n != 3){
            n = scanner.nextInt();
            n++;
            System.out.println("Siz 1 soatga bloklandingiz");
            localTime.plusHours(1);
            System.out.println(localTime);
        }



    }

}
