import java.util.*;

class Cal {

    public static long Casio(long a, long b, String op) {

        if (op.equals("+")) {
            return a + b;
        }
        else if (op.equals("-")) {
            return a - b;
        }
        else if (op.equals("*")) {
            return a * b;
        }
        else if (op.equals("/")) {
            try {
                return a / b;
            }
            catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero!");
                return 0;
            }
        }

        return 0;
    }

    public static void main(String arga[]) {

        Scanner sc = new Scanner(System.in);

        boolean status = true;

        ArrayList<Long> Values = new ArrayList<>();
        ArrayList<Character> oparator = new ArrayList<>();

        System.out.println("The Unlimited User Input Casio");

        while (status) {

            System.out.println("\nEnter your number:");

            try {

                Long first = sc.nextLong();
                Values.add(first);

            }
            catch (InputMismatchException e) {

                System.out.println("Enter Valid Number");
                sc.next();      
            }

            System.out.println("Enter Operator");

            System.out.println("1. Enter Operator : +");
            System.out.println("2. Enter Operator : -");
            System.out.println("3. Enter Operator : *");
            System.out.println("4. Enter Operator : /");
            System.out.println("5. Enter Operator : NO");

            String ch = sc.next();

            if (ch.equals("+") ||ch.equals("-") ||ch.equals("*") ||ch.equals("/")) {

                oparator.add(ch.charAt(0));

            }
            else if (ch.equalsIgnoreCase("NO")) {

                status = false;

            }
            else {

                System.out.println("Invalid Operator!");
                
                
                Values.remove(Values.size() - 1);
            }
        }

        if (Values.size() == 0) {

            System.out.println("No values entered.");
            return;
        }

        if (Values.size() == 1) {

            System.out.println(
                "The Result of ALL Calculations is :- "
                + Values.get(0)
            );

            return;
        }

        try {

            String First_ope =
                String.valueOf(oparator.get(0));

            Long start = Casio(
                Values.get(0),
                Values.get(1),
                First_ope
            );

        
            for (int i = 2; i < Values.size(); i++) {

               
                String operator =
                    String.valueOf(oparator.get(i - 1));

                Long temp = Values.get(i);

                start = Casio(
                    start,
                    temp,
                    operator
                );
            }

            System.out.println(
                "The Result of ALL Calculations is :- "
                + start
            );

        }
        catch (IndexOutOfBoundsException e) {

            System.out.println(
                "Invalid number/operator combination."
            );
        }
        finally {

            System.out.println("Built by Sanjeev");
        }

        sc.close();
    }
}