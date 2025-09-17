import java.util.Scanner;

public class InputHelper {


    private InputHelper() {}

    public static final Scanner scanner  = new Scanner(System.in);

    public static  int readChoice(String msg, int max , int min)

    {
        boolean valid = false ;
        int number = 0;
        while (!valid){
            System.out.print(msg);
            String choice = scanner.nextLine();
            try
            {
                number = Integer.parseInt(choice.trim());
                if (number >= min && number <= max){
                    valid = true;

                }
                else
                {
                    System.out.println("Error: the choice must be between " + min + " and " + max);
                }

            }

            catch (NumberFormatException e){
                System.out.println("Error: you must enter an integer");
            }



        }
        return number;
    }


}
