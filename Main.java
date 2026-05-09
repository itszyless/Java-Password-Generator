import java.util.Scanner;
import java.util.Random;

public class Main {
    private static final int MIN_LENGTH = 3;
    private static final int MAX_LENGTH = 12;

    private static final Random random = new Random();

    private static final char[] CHARS = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',  'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
    private static final char[] NUMBS = {'0', '1',  '2', '3', '4', '5', '6', '7', '8', '9'};

    private static char getRandomChar() {
        boolean upperCase = random.nextBoolean();
        if(upperCase) {
            return CHARS[random.nextInt(0, CHARS.length)];
        }

        return Character.toLowerCase(CHARS[random.nextInt(0, CHARS.length)]);
    }

    private static char getRandomNum() {
        return NUMBS[random.nextInt(0, NUMBS.length)];
    }

    private static String generatePassword(int length, boolean allowNumbers) {
        StringBuilder pass = new StringBuilder();

        for (int i = 0; i < length; i++) {
            boolean numOrChar = random.nextBoolean();
            if(numOrChar && allowNumbers) {
                pass.append(getRandomNum());
                continue;
            }

            pass.append(getRandomChar());

        }

        return pass;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int chosenLength = MIN_LENGTH;

        System.out.println("Welcome to Password Generator");

        while(true){
            System.out.print("Please enter a valid password length (" + MIN_LENGTH + " - " + MAX_LENGTH + "): ");
            if(scanner.hasNextInt()){
                int length = scanner.nextInt();
                scanner.nextLine();
                if(length < MIN_LENGTH || length > MAX_LENGTH){
                    System.err.println("Invalid password length");
                } else {
                    chosenLength = length;
                    System.out.println("Perfect, length saved!");
                    break;
                }
            } else {
                scanner.nextLine();
                System.err.println("This wasn't a valid integer!");
            }
        }

        boolean allowNumbers = false;

        while(true){
            System.out.print("Please choose if you want numbers in your password (y/n): ");
            if(scanner.hasNext()){
                String key = scanner.next();
                scanner.nextLine();
                switch (key.toLowerCase()){
                    case "y", "yes" -> allowNumbers = true;
                    case "n", "no" -> allowNumbers = false;
                    default -> {
                        System.err.println("Invalid input!");
                        continue;
                    }
                }
                break;
            }
        }

        String password = generatePassword(chosenLength, allowNumbers);

        System.out.println("Your password is: " + password);

        scanner.close();
    }
}
