//Importing the GUI Class
import javax.swing.JOptionPane;

class TelDirectSubsInputted{
    //Initialise a predifined, directly initialised array to store the usernames of all the users on the Telephone Directory system
    String[]usernames = {"user1@teldirect.com.mt", "user2@teldirect.com.mt", "user3@teldirect.com.mt"};

    //Initialise a predifined, directly initialised array to store the passwords of all the users on the Telephone Directory system
    String[]passwords = {"User123", "User234", "User345"};

    //Initialise a variable of type String to store the username entered by the user
    String username;

    //Initialise a variable of type String to store the password entered by the user
    String password;

    //Initiliase a variable to store the number of subscribers
    int size = 3; //'size' HAS BEEN SET TO '3' SINCE THE DETAILS OF THE SUBSCRIBERS HAVE ALREADY BEEN INPUTTED

    //Initiliase an array to store the first name of each subscriber
    String[]firstName = {"Alex", "Steve", "Joe"};

    //Initiliase an array to store the surname of each subscriber
    String[]surname = {"Cassar", "Cassar", "Tanti"};

    //Initiliase an array to store the full name (firstName + surname) of each subscriber
    String[]fullName = {"Alex Cassar", "Steve Cassar", "Joe Tanti"};

    //Initiliase an array to store the telephone number of each subsriber
    String[]telNo = {"79295975", "79553290", "79853268"}; //declare this variable as type String even though it can/(should) be declared as type int - to be able to put this data in a variable of type string to be outputted with GUI later on
    //declare as type string as well to be able to implement the '.equals()' and the '.length()' method - only applicable to Strings

    //Initiliase an array to store the street name of each subsriber
    String[]strName = {"Apple Street", "Lemon Street", "Orange Street"};

    //Initiliase an array to store the town of each subsriber
    String[]town = {"Luqa", "Qormi", "Luqa"};

    //Declare a variable to store which password needs to be tested depending on which username has been entered
    int passwordRequired;

    //Initialise a varaible of type int to store how many times the telephone number inputted by the user is equal to a telephone number stored in the 'telNo[]' array
    int validTelNoCounter = 0; //Used for validation

    //Initialise a varaible of type int to store the length of the telephone number inputted by the user using the '.length()' method
    int validTelNoLimit = 0; //Used for validation

    //Initiliase an array to store the contents of a certain array in this array depending on the type of search the user chose from the search menu in the 'searchForSubscriber' method
    String[]searchTestData = new String[100]; //Used to store the appropriate test data depending on the type of search the user has opted for

    //Initiliase an array to store the different necessary outputs that need to be outputted for the different types of searches depending on the user's choice from the search menu in the 'searchForSubscriber' method
    String[]searchNecessaryOutput = {"first name", "surname", "full name", "telephone number", "street name", "town"}; //Used to store different string literals which are outputted depending on the type of search the user has opted for

    //Initiliase an array to store the different necessary outputs that need to be outputted when the main menu is outputted
    String[]logoutQuitNecessaryOutput = {"Quit", "Logout and Quit", "quit", "logout and quit"}; //Used to store different string literals which are outputted depending on whether the user has logged in or not, and which method is being executed

    //Declare a variable to store the actual string literal that needs to be outputted from the array 'logoutQuitNecessaryOutput'
    String logoutQuitActualOutput;

    //Initialise variable quit of type boolean to act as a switch - to control the do while loop in the method 'quit'
    boolean quit = false;

    //Initiliase variable username of type boolean to test whether the username inputted by the user is valid
    boolean usernameValid = false;

    //Initiliase variable password of type boolean to test whether the password inputted by the user is valid
    boolean passwordValid = false;

    //Initiliase variable usernamePasswordInputted of type boolean to test whether the username and the password of the user were inputted
    boolean usernamePasswordInputted = false; //This variable is only set to true if the username and password are both valid - IMP

    //Initiliase variable detailsInputted of type boolean to test whether the details of the subscribers were inputted
    boolean detailsInputted = true; //'false' HAS BEEN CHANGED TO 'true' SINCE THE DETAILS OF THE SUBSCRIBERS HAVE ALREADY BEEN INPUTTED

    //Initialise variable validTelNo of type boolean to check whether the telephone number is valid - validation
    boolean validTelNo = false; //- telephone number is valid if it is original - a number exaclty like it hasn't been inputted yet
    // - and if it is exactly 8 numbers long

    //Initialise variable validSubscriberMenuChoice of type boolean to check whether the choice of the user is within the appropriate range - validation
    boolean validSubscriberMenuChoice = false;

    //Initialise variable validQuit of type boolean to check whether the choice of the user to quit is valid - validation
    boolean validQuit = false;

    //Creating the main method
    public static void main(String args[]){
        TelDirectSubsInputted myTelDirectSubsInputted = new TelDirectSubsInputted();
        myTelDirectSubsInputted.run();
    }

    //Creating a method called run
    public void run(){
        //Display a welcome message using GUI
        JOptionPane.showMessageDialog (null, "Welcome to the Telephone Directory Application.");

        //Use a do-while loop to keep the program running whilst the user has not chosen to quit
        do{
            //Clear the screen
            System.out.print("\f"); //Include this line of code to clear the screen just in case the 'PauseClrScr.clrscr()' 
            // - wasn't called in the method being executed because that particular method was exited/quitted by the user at an early stage and therefore th line where the 'PauseClrScr.clrscr()' is called wasn't reached yet

            //Use an if-else statement to declare the variable 'logoutQuitActualOutput' with the actual string literal that needs to be outputted from the array 'logoutQuitNecessaryOutput' depending on whether the user has logged in or not
            if(usernamePasswordInputted==false) logoutQuitActualOutput = logoutQuitNecessaryOutput[0];
            else logoutQuitActualOutput = logoutQuitNecessaryOutput[1];

            //Initialising the main menu
            String menu = "Menu:\n1. Login\n2. Enter Subscribers' Details\n3. Output Directories\n4. Search for a Specific Subscriber\n5. " + logoutQuitActualOutput + "\n\nEnter choice (1-5):";

            //Use a try catch block to avoid the program from terminating due to a runtime error that might occur
            //A runtime error would occur if the user inputs a letter or a blank space (just presses the ENTER key)
            try{
                //Output the main menu using GUI
                String choice = JOptionPane.showInputDialog(menu);
                int menuChoice = Integer.parseInt(choice); //typcecasting

                //Use a switch case to execute the necessary statement/s following the choice of the user by linking to the necessary method
                switch(menuChoice){
                    case 1: login(); break; //login method
                    case 2: enterSubscribersDetails(); break; //enterSubscribersDetails method
                    case 3: outputDirectories(); break; //outputDirectories method
                    case 4: searchForSubscriber(); break; //searchForSubscriber method
                    case 5: logoutQuit(); break; //logoutQuit method
                    default: JOptionPane.showMessageDialog(null, "Invalid Choice! Please pick an option between 1-5."); //default condition - making use of GUI
                }
            }catch(Exception e){
                //If a runtime error does occur, the catch statement will output "Something went wrong"
                JOptionPane.showMessageDialog(null, "Something went wrong."); //Making use of GUI
            }
        }while(!quit);
    }

    //Creating a method called login
    public void login(){
        //Use an if-else statement to allow the user to enter his/her username and password only if they haven't been inputted yet
        if(usernamePasswordInputted==false){
            System.out.println("1. Login"); //Output the title of the method

            //Use a do-while loop to keep asking the user to enter his/her username until a valid username is inputted - this can happen an infinte amount of time - no limit
            do{
                username = JOptionPane.showInputDialog("Enter your Username"); //Ask the user to enter his/her username with GUI

                //User a for-loop to test the username inputted by the user against the usernames stored on the system in the array 'usernames[]' - validation
                for(int i=0; i<3; i++){
                    if(username.equals(usernames[i])){ //Making use of the .equals() method to compare 2 Strings
                        //Set the boolean variable usernameValid to true once a valid username has been inputted
                        usernameValid = true;

                        //Identify the password required depending on which account the user logged-in on
                        passwordRequired = i;
                    }
                }

                //Output a note/prompt to the user to inform him/her about an error that he/she might be making whilst trying to log in
                if(usernameValid==false) JOptionPane.showMessageDialog(null, "Username is invalid! (Be careful of upper case and lower case letters)."); //Making use of GUI

            }while(!usernameValid);

            //Use a do-while loop to ask the user to enter his/her password for 3 times until a valid password is inputted - this loop only iterates 3 times -limit of 3
            outer:  for(int i=3; i>0; i--){ //labeling the loop 'outer' so that it can be direclty accessed and broken out of when the 'break' within the loop is reached
                password = JOptionPane.showInputDialog("Enter your Password"); //Ask the user to enter his/her password with GUI

                if(password.equals(passwords[passwordRequired])){ //Making use of the .equals() method to compare 2 Strings
                    JOptionPane.showMessageDialog(null, "Acces Granted."); //Make use of GUI

                    //Set the boolean variable passwordValid to true once a valid password has been inputted
                    passwordValid = true; 

                    //Set the boolean variable usernamePasswordInputted to true once the username and password have both been inputted
                    usernamePasswordInputted = true; //only set this variable to true if the username and password are both valid - IMP

                    break outer; //Use a break to exit the for-loop labeled 'outer' if the password is correct even if 'i' is not '0' yet
                }

                if(passwordValid==false){
                    JOptionPane.showMessageDialog(null, "Password is invalid! Chances left to enter password: " + (i-1)); //Make use of GUI 
                    //do 'i-1' since i is decremented at the end of the loop - after the statements within the for-loop have been executed

                    if(i!=1) JOptionPane.showMessageDialog(null, "Be careful of upper case and lower case letters."); //Making use of GUI
                    //Use this condition to only output this line if the user still has a chance to enter the password 
                    //- when 'i' is 1, the loop would be iterating for the 3rd time, and so won't iterate again since the for-loop was made to loop 3 times only
                }
            }

            if(passwordValid==false){
                JOptionPane.showMessageDialog(null, "Password entered incorreclty for 3 times. Account: " + usernames[passwordRequired] + " is locked for 30 minutes."); //Making use of GUI
                quit = true; //Set the boolean variable quit to true once the user has tried to enter the password three times unsuccessfully
            }
        }
        else JOptionPane.showMessageDialog(null, "Username and Password were already inputted!"); //Make use of GUI
    }

    //Creating a method called enterSubscribers
    public void enterSubscribersDetails(){
        //Use an if-else statement to allow the user to enter the details of the subscribers only if the username and password have been inputted and are valid - security
        if(usernamePasswordInputted==true){
            //Use an if-else statement to allow the user to enter the details of the subscribers only if they haven't been inputted yet
            if(detailsInputted==false){
                System.out.println("2. Enter Subscribers' Details"); //Output the title of the method

                //Ask the user for the number of subscribers
                System.out.print("\nEnter number of subscribers: ");
                size = Keyboard.readInt();

                //Use a for-loop to enter the details of the subscribers
                for(int i=0; i<size; i++){
                    //Enter name of each subscriber - store in array 'firstName'
                    System.out.print("\nEnter First Name of Subscriber " + (i+1) + ": ");
                    firstName[i] = Keyboard.readString();

                    //Enter surname of each subscriber - store in array 'surname'
                    System.out.print("Enter Surname of Subscriber " + (i+1) + ": ");
                    surname[i] = Keyboard.readString();

                    //Store the full name of the subsriber by concatenating the first name with the last name, with a space in between
                    fullName[i] = (firstName[i] + " " + surname[i]); //brackets '()' are extra - but you can still put them - visually better with brackets

                    //Use a do-while loop to prompt the user to enter the telephone number until a valid telephone number is inputted - validation
                    do{
                        //Enter telephone number of each subscriber - store in array 'telNo'
                        System.out.print("Enter Telephone Number of Subscriber " + (i+1) + ": ");
                        telNo[i] = Keyboard.readString();

                        //User a for-loop to test the telephone number inputted by the user against the telephone numbers stored on the system in the array 'telNo[]' - validation
                        for(int j=0; j<size; j++){
                            if(telNo[i].equals(telNo[j])) validTelNoCounter++; //'validTelNoCounter' should equal to 1 for the telephone number to be valid
                            //It should equal to 1 since it should equal to itself once
                            //If it equals to more than 1, then this means that this telephone number has been inputted more than once - this is not accepted by the program since each telephone number is unique
                        }

                        //Use an if-else statement to test wether the telephone number inutted by the user is valid - validation
                        if(validTelNoCounter==1){
                            validTelNoLimit = telNo[i].length(); //Obtain the length of the telephone number inputted by the user by using the .length() method

                            if(validTelNoLimit==8) validTelNo=true; //Set the boolean variable validTelNo to true if the telephone number is 8 numbers long making it valid - validation
                            //Output the necessary prompts depending on what error has been made
                            else if(validTelNoLimit>8) JOptionPane.showMessageDialog(null, "Telephone Number is invalid! " + telNo[i] + " is longer than 8 numbers."); // - making use of GUI
                            else if(validTelNoLimit<8) JOptionPane.showMessageDialog(null, "Telephone Number is invalid! " + telNo[i] + " is shorter than 8 numbers."); // - making use of GUI
                        }
                        else JOptionPane.showMessageDialog(null, "Telephone Number is invalid! " + telNo[i] + " was already inputted."); // - making use of GUI

                        validTelNoCounter=0; //Set the variable validTelNoCounter to 0 so that the telephone number inputted by the user can be tested again
                    }while(!validTelNo);

                    validTelNo = false; //Set the boolean variable validTelNo to false so that the telephone number inputted by the user can be tested again

                    //Enter street name of each subscriber - store in array 'strName'
                    System.out.print("Enter Street Name of Subscriber " + (i+1) + ": ");
                    strName[i] = Keyboard.readString();

                    //Enter town of each subscriber - store in array 'town'
                    System.out.print("Enter Town of Subscriber " + (i+1) + ": ");
                    town[i] = Keyboard.readString();
                }

                //Set the boolean variable detailsInputted to true once the details of the subsribers have been inputted
                detailsInputted = true;

                PauseClrScr.clrscr(); //Call the static method 'clrscr' within the public class 'PauseClrScr' to be executed
            }
            else JOptionPane.showMessageDialog(null, "Subscribers' Details were already inputted!"); //Make use of GUI
        }
        else JOptionPane.showMessageDialog(null, "Username and Password were not inputted yet!"); //Make use of GUI
    }

    //Creating a method called outputDirectories
    public void outputDirectories(){
        //Use an if-else statement to allow the user to enter the details of the subscribers only if the username and password have been inputted and are valid - security
        if(usernamePasswordInputted==true){
            //Use an if-else statement to make sure that the subscribers' details have been inputted
            if(detailsInputted==true){
                //Initialising the subscribers' menu
                String subsribersMenu = "Subscribers' Menu:\n"; //Declare a variable to store a menu of all the subsribers and store 'Subscribers' Menu' in it

                //Use a for loop to store each subscriber in the variable 'subsribersMenu'
                for(int i=0; i<size; i++){
                    subsribersMenu+=((i+1) + ". " + fullName[i] + "\n"); //brackets '()' are extra - but you can still put them - visually better with brackets
                }

                //Add an option to quit this method (to quit outputting the directories of the subscribers)
                subsribersMenu+=((size+1) + ". Quit\n");

                //Add a prompt to the menu 'subsribersMenu'
                subsribersMenu+=("\nEnter Choice (1-" + (size+1) + "):"); //brackets '()' are extra - but you can still put them - visually better with brackets

                //Declare variables outside the do-while loop - or else they will be declared as local variables of the loop and won't be available for use throughout the whole method
                String choice; //Declare variable choice of type String to store the choice of the user
                int menuChoice=0; //Initialise variable menuChoice of type String to store the typecasted choice of the user

                //Initialise variable outputDirectQuit of type boolean to act as a switch - to control the do while loop
                boolean outputDirectQuit = false;

                //Use a do-while loop to output the menu of the subsribers and the directory of the chosen subsribers until the user has chosen to quit the method
                do{
                    System.out.println("3. Output Directories"); //Output the title of the method

                    //Use a do-while loop to prompt the user to choose a subscriber from the subscriber menu until a valid menu choice is inputted - validation
                    do{
                        //Use a try catch block to avoid the program from terminating due to a runtime error that might occur
                        try{
                            //Output the subscribers' menu using GUI
                            choice = JOptionPane.showInputDialog(subsribersMenu);
                            menuChoice = Integer.parseInt(choice); //typecasting

                            //Use an if-else statement to test the compound condition
                            if((menuChoice>=1) && (menuChoice<=size) ||(menuChoice==(size+1))){
                                //Set the boolean variable validSubscriberMenuChoice to true if the user's choice is valid - validation
                                validSubscriberMenuChoice = true;
                            }
                            else JOptionPane.showMessageDialog(null, "Invalid Choice! Please pick an option between 1-" + (size+1) + ".");
                        }catch(Exception e){
                            JOptionPane.showMessageDialog(null, "Something went wrong.");
                        }
                    }while(!validSubscriberMenuChoice);

                    validSubscriberMenuChoice = false; //Set the boolean variable validSubscriberMenuChoice to false so that the choice of the user can be tested again

                    //Use an if-else statement to test whether the user has chosen to quit the method
                    if(menuChoice==(size+1)){
                        JOptionPane.showMessageDialog(null, "Quitting...");
                        outputDirectQuit = true; //Set the boolean variable outputDirectQuit to true once the user has chosen to quit this method
                    }

                    //Use an if-else statament to test whether the user has chosen to quit
                    if(!outputDirectQuit){
                        //Output the directory of the necessary subscriber

                        //Output the name of the chosen subscriber - Directory Title
                        System.out.println("\nThe Directory of " + fullName[(menuChoice-1)] + " (Subscriber " + menuChoice + "):");
                        //Output a seperation line
                        System.out.println("----------------------------------------------------------------------------------------------------");

                        //Output the directory of the chosen subscriber
                        System.out.println("\nTelephone Number: " + telNo[(menuChoice-1)]);
                        System.out.println("Street Name: " + strName[(menuChoice-1)]);
                        System.out.println("Town: " + town[(menuChoice-1)]);

                        //Output a seperation line
                        System.out.println("\n----------------------------------------------------------------------------------------------------");

                        PauseClrScr.clrscr(); //Call the static method 'clrscr' within the public class 'PauseClrScr' to be executed
                    }
                }while(!outputDirectQuit);
            }
            else JOptionPane.showMessageDialog(null, "Details of subscribers were not inputted yet!"); //Make use of GUI
        }
        else JOptionPane.showMessageDialog(null, "Username and Password were not inputted yet!"); //Make use of GUI
    }

    //Creating a method called searchForSubscriber
    public void searchForSubscriber(){
        //Use an if-else statement to allow the user to enter the details of the subscribers only if the username and password have been inputted and are valid - security
        if(usernamePasswordInputted==true){
            //Use an if-else statement to make sure that the subscribers' details have been inputted
            if(detailsInputted==true){
                System.out.println("4. Search for a Specific Subscriber"); //Output the title of the method

                //Initialising the search menu
                String searchMenu = "Search Menu:\n1. Search by First Name\n2. Search by Surname\n3. Search by Full Name\n4. Search by Telephone Number\n5. Search by Street Name\n6. Search by Town\n7. Quit the search\n\nEnter Choice (1-7):";
                String choice;
                int menuChoice=0;

                //Declare a variable to store the string of data the user is going to input to search
                String searchData;

                //Declare a variable of type String to store a menu of all the subscribers that came up from the search
                String subsSearchMenu;

                //Initiliase an array to store the full names of all the subscribers that came up from the search
                String[]searchFullName = new String[100];

                //Initiliase an array to store the telephone number of all the subscribers that came up from the search
                String[]searchTelNo = new String[100];

                //Initiliase an array to store the street name of all the subscribers that came up from the search
                String[]searchStrName = new String[100];

                //Initiliase an array to store the town of all the subscribers that came up from the search
                String[]searchTown = new String[100];

                //Initialise a variable to store the number of subscribers that came up from the search
                int searchTrueCounter = 0;

                //Initialise a variable to act as a counter for the arrays used to store the details of the subscribers that came up from the search
                int searchArrayCounter = 0;

                //Declare variables outside the do-while loop - or else they will be declared as local variables of the loop and won't be available for use throughout the whole method
                String subsChoice; //Initialise variable choice of type String to store the choice of the user
                int subsMenuChoice=1; //Initialise variable menuChoice of type String to store the typecasted choice of the user
                //Initialise at 1 since an arithmetic operation is being done on 'subsMenuChoice' during the outputting phase
                //Initialise at 1 for the expression 'subsMenuChoice-1' to equal to '0' if the 'subsSearchMenu' is not outputted
                //^in this way, it would be referring to element 1 of index 0 of the arrays used to store the details of the subscribers who came up from the search

                //Initialise variable validSearchMenuChoice of type boolean to check whether the choice of the user is within the appropriate range - validation
                boolean validSearchMenuChoice = false;

                //Initialise variable quitSearch of type boolean to act as a switch - used to control if-else statements and do while loops
                boolean quitSearch = false;

                //Use a do-while loop for validation - the do-while loop does not let the program continue execution until a valid choice is inputted - validation
                do{
                    //Use a try catch block to avoid the program from terminating due to a runtime error that might occur
                    try{
                        //Output the search menu using GUI
                        choice = JOptionPane.showInputDialog(searchMenu);
                        menuChoice = Integer.parseInt(choice); //typcecasting

                        //switch case statement
                        switch(menuChoice){
                            //The appropriate data to be tested against the search data inputted by the user, depending on which type of search the user opted for, is being stored in the array 'searchTestData'
                            //Transmitting data from one array to another
                            //Making use of for-loop to store the necessary details of each subscriber in the array 'searchTestData'

                            case 1: 
                            for(int i=0; i<size; i++){
                                searchTestData[i]=firstName[i]; //Store the all the first names as the search data
                            } break;
                            case 2: 
                            for(int i=0; i<size; i++){
                                searchTestData[i]=surname[i]; //Store the all the surnames as the search data
                            } break;
                            case 3: 
                            for(int i=0; i<size; i++){//Store the all the full names as the search data
                                searchTestData[i]=fullName[i]; 
                            } break;
                            case 4: 
                            for(int i=0; i<size; i++){
                                searchTestData[i]=telNo[i]; //Store the all the telephone numbers as the search data
                            } break;
                            case 5: 
                            for(int i=0; i<size; i++){
                                searchTestData[i]=strName[i]; //Store the all the street names as the search data
                            } break;
                            case 6: 
                            for(int i=0; i<size; i++){
                                searchTestData[i]=town[i]; //Store the all the towns as the search data
                            } break;
                            case 7: 
                            {
                                JOptionPane.showMessageDialog(null, "Quitting the search...");
                                quitSearch = true; //Set the boolean variable quitSearch to true once the user has chosen to quit the search
                            } break;
                            default: JOptionPane.showMessageDialog(null, "Invalid Choice! Please pick an option between 1-7."); //default condition - making use of GUI
                        }
                    }catch(Exception e){
                        JOptionPane.showMessageDialog(null, "Something went wrong."); // - making use of GUI
                    }
                }while((menuChoice<1) || (menuChoice>7));

                //Use an if-else statement to execute the code in the scope only if the user hasn't chosen to quit
                if(!quitSearch){
                    //Display a note/prompt to the user to inform him/her how to exit the search - making use of GUI
                    JOptionPane.showMessageDialog(null, "At any point enter '-1' to quit the search."); //'-1' is a rogue

                    //Initialising the first part of the menu of the matches that came up from the search
                    subsSearchMenu = "Menu of Subscribers whose " + searchNecessaryOutput[menuChoice-1] + " is ";
                    //^concatenating the neccesary string literal from the variable 'searchNecessaryOutput' depending on which type of search the user opted for

                    //Use a do-while loop to allow the user to input the search data and and to allow the details of the matches to be stored in the respective arrays
                    //This loop keeps on iterating until a match is found or until the user has chosen to quit the search
                    do{
                        searchData = JOptionPane.showInputDialog("Enter " + searchNecessaryOutput[menuChoice-1] + " of subsriber/s you would like to search."); // - making use of GUI
                        //^concatenating the neccesary string literal from the variable 'searchNecessaryOutput' depending on which type of search the user opted for

                        //Use an if-else statament to test whether the user has chosen to quit
                        if(searchData.equals("-1")){ //test the input from the user by using the .equals() method
                            JOptionPane.showMessageDialog(null, "Quitting the search..."); // - making use of GUI
                            quitSearch = true; //Set the boolean variable quitSearch to true once the user has chosen to quit the search
                        }

                        //Use an if-else statement to execute the code in the scope only if the user hasn't chosen to quit
                        if(!quitSearch){
                            //Use a for-loop to test the search data inputted by the user against the details of each subscriber
                            for(int i=0; i<size; i++){
                                if(searchData.equalsIgnoreCase(searchTestData[i])){ //test the search data inputted by the user against the details of the subscribers
                                    //^make use of the .equalsIgnoreCase() method rather than the .equals() method to ignore the case in which the user inputted the search data

                                    //Increment the variable 'searchTrueCounter' every time a match is found
                                    searchTrueCounter++;

                                    //Initialising another part of the menu of the matches that came up from the search
                                    if(searchTrueCounter==1) subsSearchMenu+=searchData + ":\n";
                                    subsSearchMenu+=searchTrueCounter + ". " + fullName[i] + "\n";

                                    //Transmitting data from one array to another
                                    searchFullName[searchArrayCounter] = fullName[i]; //Store full name of match in array 'searchFullName'
                                    searchTelNo[searchArrayCounter] = telNo[i]; //Store telephone number of match in array 'searchTelNo'
                                    searchStrName[searchArrayCounter] = strName[i]; //Store street name of match in array 'searchStrName'
                                    searchTown[searchArrayCounter] = town[i]; //Store town of match in array 'searchTown'

                                    searchArrayCounter++; //Increment the variable 'searchArrayCounter' every time a match is found
                                }
                            }

                            //Use an if-else statement to execute this line if no matches were found
                            if(searchTrueCounter==0) JOptionPane.showMessageDialog(null, "No similar matches to \"" + searchData + "\" were found!"); // - making use of GUI
                        }
                    }while((searchTrueCounter==0) && (!quitSearch)); //Use the && operator since this loop needs to keep being executed if there are no similar matches to the data inputted by the user AND if the user didn't choose to quit the search

                    //Use an if-else statement to execute the code in the scope only if the user hasn't chosen to quit
                    if(!quitSearch){
                        //Initialising the final part of the menu of the matches that came up from the search
                        subsSearchMenu+="\nEnter Choice (1-" + searchTrueCounter + "), (or '-1' if you would like to quit the search):";
                        //^Display a prompt within the menu to give the user a way of exiting the search by reminding him/her of the rogue '-1'

                        //Output the number of matches that have been found
                        if(searchTrueCounter==1) JOptionPane.showMessageDialog(null, "1 match found for subscriber whose " + searchNecessaryOutput[menuChoice-1] + " is \"" + searchData + "\".");
                        else JOptionPane.showMessageDialog(null, searchTrueCounter + " matches found for subscribers whose " + searchNecessaryOutput[menuChoice-1] + " is \"" + searchData + "\".");

                        //Use a do-while loop to allow the user to view the directories of the matches that came up from the search until he/she chooses to quit the search
                        do{
                            //Output the menu only if there is more than 1 match and if the user didn't choose to search by telephone number
                            if((searchTrueCounter>1) && (menuChoice!=4)){
                                //Use a do-while loop to prompt the user to choose a subscriber from the subscriber menu until a valid menu choice is inputted - validation
                                do{
                                    //Use a try catch block to avoid the program from terminating due to a runtime error that might occur
                                    try{
                                        //Output the menu of the subscribers that came up from the search using GUI
                                        subsChoice = JOptionPane.showInputDialog(subsSearchMenu);
                                        subsMenuChoice = Integer.parseInt(subsChoice); //typecasting

                                        //Use an if-else statement to test the compound condition
                                        if((subsMenuChoice>=1) && (subsMenuChoice<=searchTrueCounter) || (subsMenuChoice==-1)){
                                            //Set the boolean variable validSearchMenuChoice to true if the user's choice is valid - validation
                                            validSearchMenuChoice = true;
                                        }
                                        else JOptionPane.showMessageDialog(null, "Invalid Choice! Please pick an option between 1-" + searchTrueCounter + " or '-1'."); // - making use of GUI
                                    }catch(Exception e){
                                        JOptionPane.showMessageDialog(null, "Something went wrong."); // - making use of GUI
                                    }
                                }while(!validSearchMenuChoice);

                                validSearchMenuChoice = false; //Set the boolean variable validSearchFirstNameMenuChoice to false so that the choice of the user can be tested again

                                //Use an if-else statament to test whether the user has chosen to quit
                                if(subsMenuChoice==-1){
                                    JOptionPane.showMessageDialog(null, "Quitting the search..."); // - making use of GUI
                                    quitSearch = true; //Set the boolean variable quitSearch to true once the user has chosen to quit the search
                                }
                            }

                            //Use an if-else statament to test whether the user has chosen to quit
                            if(!quitSearch){
                                //Output the directory of the necessary subscriber

                                //Clear the screen
                                System.out.println("\f4. Search for a Specific Subscriber"); //Output the title of the method again

                                //Output the name of the chosen subscriber - Directory Title
                                //Use if-else statement to output number of subscriber only if there is more than 1 match, and therefore if there is more than 1 subsriber to choose from the menu of the subscribers matched
                                if(searchTrueCounter>1) System.out.println("\nThe Directory of " + searchFullName[(subsMenuChoice-1)] + " (Subscriber " + subsMenuChoice + "):");
                                else System.out.println("\nThe Directory of " + searchFullName[(subsMenuChoice-1)] + ":");
                                //Output a seperation line
                                System.out.println("----------------------------------------------------------------------------------------------------");

                                //Output the directory of the chosen subscriber
                                System.out.println("\nTelephone Number: " + searchTelNo[(subsMenuChoice-1)]);
                                System.out.println("Street Name: " + searchStrName[(subsMenuChoice-1)]);
                                System.out.println("Town: " + searchTown[(subsMenuChoice-1)]);

                                //Output a seperation line
                                System.out.println("\n----------------------------------------------------------------------------------------------------");

                                PauseClrScr.clrscr(); //Call the static method 'clrscr' within the public class 'PauseClrScr' to be executed

                                //Use an if statement to quit the search automatically after the ENTER key is pressed, if there is only 1 match
                                if((searchTrueCounter==1) || (menuChoice==4)){
                                    JOptionPane.showMessageDialog(null, "Quitting the search..."); // - making use of GUI
                                    //Set the boolean variable quitSearch to true once the user has automatically chosen to quit the search by pressing the ENTER key to continue
                                    quitSearch = true;
                                }
                            }
                        }while(!quitSearch);
                    }
                }
            }
            else JOptionPane.showMessageDialog(null, "Details of subscribers were not inputted yet!"); //Make use of GUI
        }
        else JOptionPane.showMessageDialog(null, "Username and Password were not inputted yet!"); //Make use of GUI
    }

    //Creating a method called logoutQuit
    public void logoutQuit(){
        //Use an if-else statement to declare the variable 'logoutQuitActualOutput' with the actual string literal that needs to be outputted from the array 'logoutQuitNecessaryOutput' depending on whether the user has logged in or not
        if(usernamePasswordInputted==false) logoutQuitActualOutput = logoutQuitNecessaryOutput[2];
        else logoutQuitActualOutput = logoutQuitNecessaryOutput[3];

        //Declare and initialise the quit menu
        String quitMenu = ("Are you sure you want to " + logoutQuitActualOutput + "?\n1. Yes\n2. No\n\nEnter choice (1-2):");

        //Declare variables outside the do-while loop - or else they will be declared as local variables of the loop and won't be available for use throughout the whole method
        String choice; //Initialise variable choice of type String to store the choice of the user
        int menuChoice=0; //Initialise variable menuChoice of type String to store the typecasted choice of the user

        //Use a do-while loop to prompt the user to enter a choice from the quit menu until a valid menu choice is inputted - validation
        do{
            //Use a try catch block to avoid the program from terminating due to a runtime error that might occur
            try{
                //Output the quit menu with GUI
                choice = JOptionPane.showInputDialog(quitMenu);
                menuChoice = Integer.parseInt(choice); //typecasting

                if((menuChoice==1) || (menuChoice==2)){
                    validQuit = true; //Set the boolean variable validQuit to true if the user's choice is valid - validation
                }
                else JOptionPane.showMessageDialog(null, "Invalid Choice! Please pick an option between 1-2."); // - making use of GUI
            }catch(Exception e){
                JOptionPane.showMessageDialog(null, "Something went wrong."); // - making use of GUI
            }
        }while(!validQuit);

        validQuit = false; //Set the boolean variable validQuit to false so that the choice of the user can be tested again

        //Use an if statement to test the choice of the user
        if(menuChoice==1){
            if(usernamePasswordInputted==true) JOptionPane.showMessageDialog(null, "Successfully logged out of account: " + usernames[passwordRequired]); // - making use of GUI
            JOptionPane.showMessageDialog(null, "End of Program.\nGoodbye."); // - making use of GUI

            DrawingSmileTest.smileTest(); //Call the static method 'smileTest' within the public class 'DrawingSmileTest' to be executed

            //Set the boolean variable quit to true once the user has chosen and has confirmed to quit the program
            quit = true;
        }
    }
}