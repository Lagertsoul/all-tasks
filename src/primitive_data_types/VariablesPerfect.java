package primitive_data_types;

import java.util.Scanner;

public class VariablesPerfect {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextByte()) {
            byte number1 = sc.nextByte();
            System.out.println(number1);
        } else {
            System.out.println("wrong byte value");
        }

        if (sc.hasNextShort()) {
            short number2 = sc.nextShort();
            System.out.println(number2);
        } else {
            System.out.println("wrong short value");
        }

        if (sc.hasNextInt()) {
            int number3 = sc.nextInt();
            System.out.println(number3);
        } else {
            System.out.println("wrong int value");
        }

        if (sc.hasNextLong()) {
            long number4 = sc.nextLong();
            System.out.println(number4);
        } else {
            System.out.println("wrong long value");
        }

        if (sc.hasNextFloat()) {
            float number5 = sc.nextFloat();
            System.out.println(number5);
        } else {
            System.out.println("wrong float value");
        }
        
        if (sc.hasNextDouble()) {
            double number6 = sc.nextDouble();
            System.out.println(number6);
        } else {
            System.out.println("wrong double value");
        }
        
        sc.nextLine();

        if (sc.hasNextLine()) {
            String text = sc.nextLine();
            System.out.println(text);
        }

        if (sc.hasNext()) {
            String text1 = sc.next();
            if (text1.length() > 1) {
                System.out.println("need one symbol");
            } else if (text1.length() == 1) {
            char c = text1.charAt(0);
            System.out.println(c);
        } 
        }
        
        sc.close();

        }
        }