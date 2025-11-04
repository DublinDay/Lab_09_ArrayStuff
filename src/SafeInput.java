import java.util.Scanner;
public class SafeInput {
    public static String getNonZeroLenString(Scanner pipe, String prompt){
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;
    }
    public static int getInt(Scanner pipe, String prompt){
        int retVal = 0;
        String trash = "";
        boolean done = false;
        do{
            System.out.println(prompt);
            if(pipe.hasNextInt()){
                retVal=pipe.nextInt();
                pipe.nextLine();
                done=true;
            }
            else{
                System.out.println("Sorry, you must enter a double");
                pipe.nextLine(); //clear the buffer
            }
        }while(!done);
        return retVal;
    }
    public static double getDouble(Scanner pipe, String prompt){
        double result=0;
        boolean done=false;
        do{
            System.out.println(prompt);
            if(pipe.hasNextDouble()){
                result=pipe.nextDouble();
                pipe.nextLine();
                done=true;
            }
            else{
                System.out.println("Sorry, you must enter a double");
                pipe.nextLine(); //clear the buffer
            }
        }while(!done);
        return result;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int result = 0;
        boolean done = false;
        do {
            System.out.println(prompt);
            if (pipe.hasNextInt()) {
                result = pipe.nextInt();
                pipe.nextLine();
                if (result >= low && result <= high) {
                    done = true;
                } else {
                    System.out.println("the number must be between " + low + " and " + high);
                }
            } else {
                System.out.println("Sorry, enter a number");
                pipe.nextLine();
            }
        } while (!done);
        return result;
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high){
        double result =0;
        boolean done=false;
        do{
            System.out.println(prompt);
            if(pipe.hasNextDouble()){
                result= pipe.nextDouble();
                pipe.nextLine();
                if(result >= low && result<= high){
                    done=true;
                }
                else{
                    System.out.println("the number must be between "+low+" and "+high);
                }
            }
            else{
                System.out.println("Sorry, enter a number");
                pipe.nextLine();//clear the buffer
            }
        }while(!done);
        return result;
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt){
        boolean result = false;
        boolean done=false;
        String input="";
        System.out.println(prompt);
        input=pipe.nextLine();
        do{
            if(input.equalsIgnoreCase("Y")){

                result=true;
                done=true;
            }
            else if (input.equalsIgnoreCase("N")){
                result=false;
                done=true;
            }
            else{
                System.out.println("You must enter Y or N");
                result=false;
                done=true;
            }

        }while(!done);
        return result;
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx){
        String value = "";
        boolean gotAValue = false;

        do
        {
            System.out.print(prompt + ": ");
            value = pipe.nextLine();
            if(value.matches(regEx))
            {
                gotAValue = true;}
            else
            {
                System.out.println("\nInvalid input: " + value);}

        }while(!gotAValue);

        return value;
    }

}
