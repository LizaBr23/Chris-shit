import java.util.Scanner;

public class ChineseZodiac {

    
    private static final String[] animals = 
    {
        "Rat", "Ox", "Tiger", "Rabbit", "Dragon", "Snake",
        "Horse", "Sheep", "Monkey", "Rooster", "Dog", "Pig"
    };

   
    public static String getZodiacSign(int year) {
        int baseYear = 2020;
        int index = (year - baseYear) % 12;
        System.out.println("index"+ index);
       
        if (index < 0) {
            index += 12;
        }

        return animals[index];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter your birth year: ");
            try {
                year = Integer.parseInt(scanner.nextLine());

                if (year <= 0) {
                    System.out.println("Year must be a positive number. try again.");
                } else if(year < 1900 || year > 2025){
                  System.out.println("YEar must be in range of 1900 and 2025");
                }
                 else {
                    validInput = true;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. enter a valid numeric year.");
            }
        }

        String zodiacSign = getZodiacSign(year);
        System.out.println("sign is: " + zodiacSign);
    }
}