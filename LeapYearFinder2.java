import java.io.*;

import java.util.Random;
import java.util.Scanner;
import java.util.random.RandomGenerator;

public class LeapYearFinder2 {

    // Driver code
    public static void main(String[] args)
    {
        // Considering any random year
//        int year;
//
//        // scn is an object made of Scanner Class
//        Scanner scn = new Scanner(System.in);
//        year = scn.nextInt();


        int minYear = 1900;
        int maxYear = 2100;

        int randomYear = new Random().nextInt(maxYear - minYear + 1) + minYear;
        // 1st condition check- It is century leap year
        // 2nd condition check- It is leap year and not
        // century year
        if ((randomYear % 400 == 0)
            || ((randomYear % 4 == 0) && (randomYear % 100 != 0))) {

            // Both conditions true- Print leap year
            System.out.println(randomYear + " : Leap Year");
        }

        else {
            // Any condition fails- Print Non-leap year
            System.out.println(randomYear + " : Non - Leap Year");
        }
    }
}