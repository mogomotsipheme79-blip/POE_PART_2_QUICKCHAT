package com.mycompany.st10523562_quickchat_part2;

import java.util.Scanner;
import java.util.Random;

public class POE_PART_2_QUICKCHAT{

    static String[] messageIDs;
    static String[] messageHashes;
    static String[] recipients;
    static String[] messages;

    static int numSent = 0;
    static int maxMessages = 0;

    public static void main(String[] args) {
        System.out.print("Enter username: ");
        username = kb.nextLine();

System.out.print("Enter password: ");
password = kb.nextLine();

boolean loginOK = login();
    
}


    static Scanner kb = new Scanner(System.in);
    static Random rand = new Random();

   
    static String username = "admin";
    static String password = "1234";

    public static void main(String[] args) {

        
        boolean loginOK = login();

        if (!loginOK) {
            System.out.println("Too many failed logins. Goodbye.");
            return;
        }

        
        System.out.println("Welcome to QuickChat.");

        
        System.out.print("How many messages do you want to enter? ");
        maxMessages = kb.nextInt();
        kb.nextLine();

        
        messageIDs = new String[maxMessages];
        messageHashes = new String[maxMessages];
        recipients = new String[maxMessages];
        messages = new String[maxMessages];

        int option = 0;

        while (option != 3) {

            System.out.println();
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose option: ");

            option = kb.nextInt();
            kb.nextLine();

            if (option == 1) {
                sendMessage();

            } else if (option == 2) {
                System.out.println(printMessages());

            } else if (option == 3) {
                System.out.println("Exiting...");

            } else {
                System.out.println("Invalid option. Enter 1, 2 or 3.");
            }
        }

        System.out.println("Total number of messages sent: "
                + returnTotalMessages());

        kb.close();
    }

    // LOGIN METHOD
    public static boolean login() {

        int tries = 0;

        System.out.println("=== QuickChat Login ===");

        while (tries < 3) {

            System.out.print("Enter username: ");
            String user = kb.nextLine();

            System.out.print("Enter password: ");
            String pass = kb.nextLine();

            if (user.equals(username) && pass.equals(password)) {
                return true;

            } else {
                tries = tries + 1;
                System.out.println("Login failed. Tries left: "
                        + (3 - tries));
            }
        }

        return false;
    }

    
    public static boolean checkMessageID(String id) {

        return id.length() == 10;
    }

    
    public static String checkRecipientCell(String cell) {

        if (cell.length() <= 10 && cell.startsWith("+")) {
            return "Cell phone number is incorrectly formatted "
                    + "or does not contain an international code";
        }

        return "Valid";
    }

    
    public static String SentMessage(int choice) {

        if (choice == 1) {
            return "Message successfully sent";

        } else if (choice == 2) {
            return "Press 0 to delete the message";

        } else if (choice == 3) {
            return "Message successfully stored";

        } else {
            return "Invalid option";
        }
    }

    
    public static String printMessages() {

        String out = "";

        for (int i = 0; i < numSent; i++) {

            out = out + "\nMessage ID: " + messageIDs[i] + "\n";
            out = out + "Message Hash: " + messageHashes[i] + "\n";
            out = out + "Recipient: " + recipients[i] + "\n";
            out = out + "Message: " + messages[i] + "\n";
        }

        return out;
    }

    
    public static int returnTotalMessages() {
        return numSent;
    }

    
    public static String createMessageHash(String id,
                                           int msgNum,
                                           String msg) {

        String[] words = msg.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        return (id.substring(0, 2) + ":" + msgNum + ":"
                + firstWord + lastWord).toUpperCase();
    }

    // STORE MESSAGE
    public static void storeMessage() {
        System.out.println("Message stored for later.");
    }

    
    public static void sendMessage() {

        // Check limit
        if (numSent >= maxMessages) {

            System.out.println("Message limit reached. You set "
                    + maxMessages + " messages.");

            return;
        }

        System.out.print("Enter recipient cell number: ");
        String recip = kb.nextLine();

        String check = checkRecipientCell(recip);

        if (!check.equals("Valid")) {

            System.out.println(check);
            return;
        }

        System.out.print("Enter your message: ");
        String msg = kb.nextLine();

        if (msg.length() > 250) {

            System.out.println(
                    "Please enter a message of less than 250 characters.");

            return;
        }

        // Generate 10-digit message ID
        long idNum = 1000000000L
                + (long) (Math.random() * 9000000000L);

        String msgId = String.valueOf(idNum);

        if (!checkMessageID(msgId)) {

            System.out.println("Message ID error");
            return;
        }

        int msgNum = numSent + 1;

        String hash = createMessageHash(msgId, msgNum, msg);

        // Menu
        System.out.println("\n1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");

        System.out.print("Choice: ");
        int sendChoice = kb.nextInt();
        kb.nextLine();

        String results = SentMessage(sendChoice);
        System.out.println(results);

        if (sendChoice == 1) {

            messageIDs[numSent] = msgId;
            messageHashes[numSent] = hash;
            recipients[numSent] = recip;
            messages[numSent] = msg;

            numSent = numSent + 1;

            System.out.println("\n--- Message Details ---");
            System.out.println("Message ID: " + msgId);
            System.out.println("Message Hash: " + hash);
            System.out.println("Recipient: " + recip);
            System.out.println("Message: " + msg);
            System.out.println("-----------------------");

        } else if (sendChoice == 2) {

            System.out.print("Press 0 to confirm delete: ");
            int del = kb.nextInt();
            kb.nextLine();

            if (del == 0) {
                System.out.println("Message deleted");
            }

        } else if (sendChoice == 3) {

            storeMessage();
        }
    }
}
