import java.util.Random;
import java.util.Scanner;

/**
 *
 * MathTutor Program
 * -----------------
 * A console-based math practice tool that randomly generates arithmetic problems.
 * Supports configurable ranges and a 10-question test mode.
 *
 * Features demonstrated:
 * - Input validation and exception handling
 * - Random number generation
 * - Modular design with static helper methods
 *
 * @author David Offutt
 */

public class MathTutor {

    static Scanner input = new Scanner(System.in); // defining input method
    static Random randNum = new Random(); // defining random method
    static int addSubMinRange = 1, addSubMaxRange = 1000, multDivMinRange = 1, multDivMaxRange = 1000; // multDivMaxRange = 1, multDivMinRange = 1000;// default number ranges
    static final int ADD_OR_SUBTRACT = 1; // Problem type selectors
    static final int MULTIPLY_OR_DIVIDE = 2;


    /**
     * Trims whitespace and concatenates user input to form a valid integer.
     * @return Parsed integer from user input
     */
    static int getTrimmedIntegerInput() {
        while (true) {
            try {
                String userInput = input.nextLine().replaceAll("\\s+", ""); // Remove all spaces
                return Integer.parseInt(userInput); // Convert to integer
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid integer.");
            }
        }
    }
    
    /**
     * Displays a menu for selecting the type of arithmetic operation.
     *
     * @return A character representing the chosen arithmetic operation ('+', '-', '*', '/')
     * @throws IllegalArgumentException If the user inputs an invalid selection
     */

    static char getOperationChoice() throws IllegalArgumentException {
        int user_choice = 0; // defining the user's choice as a variable
        char return_choice = 'a';
        boolean validating = true;
        while (validating) {
            try{
                System.out.print("\n" +
                "1. Addition problem\n" +
                "2. Subtraction problem\n" +
                "3. Multiplication problem\n" +
                "4. Division problem\n" +
                "Enter your choice (1 - 4): ");
                user_choice = getTrimmedIntegerInput(); // get trimmed integer input
                if(user_choice<1||user_choice>4) {
                    throw new IllegalArgumentException("ERROR - IllegalArgumentException: Please make a selection between 1 and 4.");
                }
                else {
                        validating = false;
                }
            }
            catch(Exception e){
                System.out.println("ERROR - Input not an integer 1-4.");
                
            }
        }
        switch (user_choice){
            case 1: return_choice = '+'; break;
            case 2: return_choice = '-'; break;
            case 3: return_choice = '*'; break;
            case 4: return_choice = '/'; break;
        }
        return return_choice;
    }

    /**
     * Displays the main menu and prompts the user for a choice.
     *
     * @return An integer representing the user's choice from the menu.
     * @throws IllegalArgumentException If the user inputs an invalid selection.
     */

    static int getMenuChoice() throws IllegalArgumentException { //Menu displaying/receiving user input function
        int user_choice = 0; // defining the user's choice as a variable
        boolean validating = true;
        while (validating) {
            try{
                System.out.print("Math Tutor\n1. Addition problem\n2. Subtraction problem\n3. Multiplication problem\n4. Division problem\n5. Test\n6. Settings\n7. Quit\nEnter your choice (1 - 7): ");
                user_choice = getTrimmedIntegerInput(); // get trimmed integer input
                if(user_choice<1||user_choice>7) {
                    throw new IllegalArgumentException("ERROR - IllegalArgumentException: Please make a selection between 1 and 7.");
                    }
                else {
                    validating = false;
                }
            }
            catch(Exception e){
                System.out.println("ERROR - Input not an integer 1-7.");
                
            }
        }
        return user_choice;
    }
    /**
     * Generates an addition problem and prompts the user to solve it.
     *
     * @return 1 if the user answers correctly, 0 otherwise
     */
    static int additionProblem() { //Addition Method
        int randint_01 = getRandomNumber(ADD_OR_SUBTRACT);
        int randint_02 = getRandomNumber(ADD_OR_SUBTRACT);
        int width = Math.max(String.valueOf(randint_01).length(), String.valueOf(randint_02).length());
        boolean validating = true;
        int user_answer = 0;
        while (validating)
            try{
                System.out.printf("%" + (width + 2) + "d%n+ %" + (width) + "d%n%s%n",randint_01, randint_02,"-".repeat(width + 2));
                user_answer = getTrimmedIntegerInput();
                validating = false;
            }
            catch (Exception e){
                System.err.println("An error has occurred as a result of user input: " + e.getMessage() + "\nPlease enter a valid integer.") ;
                
            }
        if (user_answer ==  (randint_01+randint_02)) {
            System.out.println("Congratulations! that is the correct answer.");
            return 1;
        }
        else {
            System.out.println("Incorrect, the correct answer is: " + (randint_01+randint_02));
            return 0;
        }
    }

    /**
     * Generates a subtraction problem and prompts the user to solve it.
     *
     * @return 1 if the user answers correctly, 0 otherwise
     */
    static int subtractionProblem(){ //Subtraction Method
        int randint_01 = getRandomNumber(ADD_OR_SUBTRACT);
        int randint_02 = getRandomNumber(ADD_OR_SUBTRACT);
        int width = Math.max(String.valueOf(randint_01).length(), String.valueOf(randint_02).length());
        boolean validating = true;
        int user_answer = 0;
        while (validating)
            try{
                System.out.printf("%" + (width + 2) + "d%n- %" + (width) + "d%n%s%n",randint_01, randint_02,"-".repeat(width + 2));
                user_answer = getTrimmedIntegerInput();
                validating = false;
            }
            catch (Exception e){
                System.err.println("An error has occurred as a result of user input: " + e.getMessage());
                
            }
        if (user_answer ==  (randint_01-randint_02)) {
            System.out.println("Congratulations! that is the correct answer.");
            return 1;
        }
        else {
            System.out.print("Incorrect, the correct answer is: " + (randint_01-randint_02) + "\n");
            return 0;
        }
    }

    /**
     * Generates a multiplication problem and prompts the user to solve it.
     *
     * @return 1 if the user answers correctly, 0 otherwise
     */
    static int multiplicationProblem(){ //Multiplication Method
        int randint_01 = getRandomNumber(MULTIPLY_OR_DIVIDE);
        int randint_02 = getRandomNumber(MULTIPLY_OR_DIVIDE);
        int width = Math.max(String.valueOf(randint_01).length(), String.valueOf(randint_02).length());
        boolean validating = true;
        int user_answer = 0;
        while (validating)
            try{
                System.out.printf("%" + (width + 2) + "d%nx %" + (width) + "d%n%s%n",randint_01, randint_02,"-".repeat(width + 2));
                user_answer = getTrimmedIntegerInput();
                validating = false;
            }
            catch (Exception e){
                System.err.println("An error has occurred as a result of user input: " + e.getMessage());
                
            }
        if (user_answer ==  (randint_01*randint_02)) {
            System.out.println("Congratulations! that is the correct answer.");
            return 1;
        }
        else {
            System.out.println("Incorrect, the correct answer is: " + (randint_01*randint_02));
            return 0;
        }
    }
    /**
     * Generates a division problem with whole number division and prompts the user to solve it.
     * Ensures that the division results in an integer (no remainder).
     *
     * @return 1 if the user answers correctly, 0 otherwise
     */
    static int divisionProblem() { //Division Method
        int randint_01 = getRandomNumber(MULTIPLY_OR_DIVIDE);
        int randint_02 = getRandomNumber(MULTIPLY_OR_DIVIDE);
        boolean validating = true;
        while (validating) {
            if (randint_02 == 0 || randint_01%randint_02!=0) {
                randint_01 = getRandomNumber(MULTIPLY_OR_DIVIDE);
                randint_02 = getRandomNumber(MULTIPLY_OR_DIVIDE);
            }
            else {
                validating = false;
            }
        }int width = Math.max(String.valueOf(randint_01).length(), String.valueOf(randint_02).length());
        validating = true;
        int user_answer = 0;
        while (validating)
            try{
                System.out.printf("%" + (width + 2) + "d%n÷ %" + (width) + "d%n%s%n",randint_01, randint_02,"-".repeat(width + 2));
                user_answer = getTrimmedIntegerInput();
                validating = false;
            }
            catch (Exception e){
                System.err.println("An error has occurred as a result of user input: " + e.getMessage());
                
            }
        if (user_answer ==  (randint_01/randint_02)) {
            System.out.println("Congratulations! that is the correct answer.");
            return 1;
        }
        else {
            System.out.println("Incorrect, the correct answer is: " + (randint_01/randint_02));
            return 0;
        }
    }
    
    /**
     * Runs the test mode where the user answers 10 randomly generated arithmetic problems of a selected type.
     */

    static void testMode() {
        char operation = getOperationChoice();
        int correctAnswers = 0;

        for (int i = 1; i <= 10; i++) {
            if (operation == '+') {
                correctAnswers += additionProblem();
            }
            else if (operation == '-') {
                correctAnswers += subtractionProblem();
            }
            else if (operation == '*') {
                correctAnswers += multiplicationProblem();
            }
            else if (operation == '/') {
                correctAnswers += divisionProblem();
            }
        }

        System.out.println("\nTest Completed! You got " + correctAnswers + "/10 correct.");
    }

    /**
     * Generates a random integer within the configured range for a given operation type.
     *
     *
     * The method distinguishes between addition and subtraction OR multiplication and division
     * problems utilizing predefined constants to determine the type of problem
     *
     * @param typeSelector Operation type selector: ADD_OR_SUBTRACT and MULTIPLY_OR_DIVIDE are
     *                     descriptive of the operation to be utilized
     * @return A randomly generated integer within the appropriate range
     * @throws IllegalArgumentException if an invalid type selector is provided
     */

static int getRandomNumber(int typeSelector) {
    int min, max;
    switch (typeSelector) {
        case ADD_OR_SUBTRACT:
            min = addSubMinRange;
            max = addSubMaxRange;
            break;
        case MULTIPLY_OR_DIVIDE:
            min = multDivMinRange;
            max = multDivMaxRange;
            break;
        default:
            throw new IllegalArgumentException("Invalid type selector. Use ADD_SUB or MULT_DIV.");
    }
    return randNum.nextInt(max - min + 1) + min;
}
    /**
     * Displays the settings menu allowing the user to configure number ranges.
     */

    static void settingsMenu() {
        int user_choice = 0; // defining the user's choice as a variable
        boolean validating = true;
        while (validating) {
            try{
                System.out.print("Settings Menu\n1. Addition/Subtraction min/max\n2. Multiplication/Division min/max\nEnter your choice (1 - 2): ");
                user_choice = getTrimmedIntegerInput();
                if(user_choice<1||user_choice>2) {
                    throw new IllegalArgumentException("ERROR - IllegalArgumentException: Please make a selection between 1 and 2.");
                    }
                else {
                    validating = false;
                }
            }
            catch (Exception e){
                System.err.println("An error has occurred as a result of user input: " + e.getMessage() + "\nPlease enter a valid integer 1-2.") ;
                
            }
        }
        validating = true;
        if (user_choice == 1) {
            while (validating) {
                try{
                    System.out.print("Please enter the minimum number range for addition/subtraction problems: ");
                    addSubMinRange = getTrimmedIntegerInput();
                    System.out.print("Please enter the maximum number range for addition/subtraction problems: ");
                    addSubMaxRange = getTrimmedIntegerInput();
                    if(addSubMinRange >= addSubMaxRange) {
                        throw new IllegalArgumentException("ERROR - IllegalArgumentException: Minimum range must be less than maximum range.");
                        }
                    else {
                        validating = false;
                    }
                }
                catch (Exception e){
                    System.err.println("An error has occurred as a result of user input: " + e.getMessage() + "\nPlease enter a valid integers for the minimum and maximum ranges.") ;
                    
                }
            }
        }
        else if (user_choice == 2) {
            while (validating) {
                try{
                    System.out.print("Please enter the minimum number range for Multiplication/Division problems: ");
                    multDivMinRange = getTrimmedIntegerInput();
                    System.out.print("Please enter the maximum number range for Multiplication/Division problems: ");
                    multDivMaxRange = getTrimmedIntegerInput();
                    if(multDivMinRange >= multDivMaxRange) {
                        throw new IllegalArgumentException("ERROR - IllegalArgumentException: Minimum range must be less than maximum range.");
                        }
                    else {
                        validating = false;
                    }
                }
                catch (Exception e){
                    System.err.println("An error has occurred as a result of user input: " + e.getMessage() + "\nPlease enter a valid integers for the minimum and maximum ranges.") ;
                    
                }
            }
        }
    }
    /**
     * Main method that runs the Math Tutor program, continuously displaying the menu until the user chooses to exit.
     */
    public static void main(String[] args) {

        boolean looping = true;
        while (looping) {
            int user_input = getMenuChoice();
            switch (user_input) {
                case 1: additionProblem(); break;
                case 2: subtractionProblem(); break;
                case 3: multiplicationProblem(); break;
                case 4: divisionProblem(); break;
                case 5: testMode(); break;
                case 6: settingsMenu(); break;
                case 7: System.exit(0);
            }
        }
    input.close();
    }
}