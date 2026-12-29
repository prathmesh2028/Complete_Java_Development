package Basic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class InputOutputInJava {
    public static void main(String[] args) throws IOException {

        System.out.println("Hello world...!");
//        int num = System.in.read(); // it gives ascii value of that number
//        System.out.println(num);

//        InputStreamReader in = new InputStreamReader(System.in);
//        BufferedReader bf = new BufferedReader(in);
//        int num = Integer.parseInt(bf.readLine());
//        System.out.println(num);
//
//        bf.close();
//        in.close();




        //================================================================
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(num);


    }
}
