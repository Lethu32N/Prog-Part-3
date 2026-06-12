import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class QuickChatApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to QuickChat");

        String username;

        while (true) {

            System.out.print("Create username: ");
            username = sc.nextLine().trim();

            if (Login.checkUserName(username)) {
                break;
            }

            System.out.println("Username is not correctly formatted.");
        }

        String password;

        while (true) {

            System.out.print("Create password: ");
            password = sc.nextLine().trim();

            if (Login.checkPasswordComplexity(password)) {
                break;
            }

            System.out.println("Password is not correctly formatted.");
        }

        String phone;

        while (true) {

            System.out.print("Enter cellphone number: ");
            phone = sc.nextLine().trim();

            if (Login.checkPhoneNumber(phone)) {
                break;
            }

            System.out.println("Cell phone number incorrectly formatted.");
        }

        System.out.println(
                Login.registerUser(
                        username,
                        password,
                        phone));

        System.out.println("\nLogin");

        boolean loginSuccess = false;

        while (!loginSuccess) {

            System.out.print("Username: ");
            String loginUsername = sc.nextLine().trim();

            System.out.print("Password: ");
            String loginPassword = sc.nextLine().trim();

            loginSuccess = Login.loginUser(
                    username,
                    password,
                    loginUsername,
                    loginPassword);

            System.out.println(
                    Login.returnLoginStatus(
                            loginSuccess,
                            username));
        }

        MessageManager manager = new MessageManager();

        System.out.print(
                "\nHow many messages do you want to enter? ");

        int totalMessages;

        try {

            totalMessages =
                    Integer.parseInt(
                            sc.nextLine().trim());

        } catch (Exception e) {

            System.out.println("Invalid number.");
            return;
        }

        for (int i = 0; i < totalMessages; i++) {

            System.out.println(
                    "\nMessage "
                            + (i + 1)
                            + " of "
                            + totalMessages);

            System.out.print("Recipient: ");
            String recipient =
                    sc.nextLine().trim();

            System.out.print("Message: ");
            String content =
                    sc.nextLine();

            System.out.println("\n1. Send");
            System.out.println("2. Store");
            System.out.println("3. Disregard");

            System.out.print("Choose option: ");
            String choice =
                    sc.nextLine().trim();

            String flag;

            switch (choice) {

                case "1":
                    flag = "Sent";
                    break;

                case "2":
                    flag = "Stored";
                    break;

                case "3":
                    flag = "Disregard";
                    break;

                default:
                    System.out.println("Invalid option.");
                    i--;
                    continue;
            }

            Message message =
                    new Message(
                            username,
                            recipient,
                            content,
                            flag);

            if (!message.isRecipientValid()) {

                System.out.println(
                        "Recipient number invalid.");
                continue;
            }

            if (!message.isContentLengthOk()) {

                System.out.println(
                        "Message exceeds 250 characters by "
                                + (content.length() - 250));

                continue;
            }

            manager.addMessage(message);

            System.out.println(
                    "\nMessage ID: "
                            + message.getId());

            System.out.println(
                    "Message Hash: "
                            + message.getHash());

            System.out.println(
                    message.printMessage());
        }

        boolean exit = false;

        while (!exit) {

            System.out.println(
                    "\n===== QUICKCHAT MENU =====");

            System.out.println(
                    "1. Display sender and recipient of sent messages");

            System.out.println(
                    "2. Display longest stored message");

            System.out.println(
                    "3. Search message by ID");

            System.out.println(
                    "4. Search messages by recipient");

            System.out.println(
                    "5. Delete message by hash");

            System.out.println(
                    "6. Display report");

            System.out.println(
                    "7. Save messages");

            System.out.println(
                    "8. Load messages");

            System.out.println(
                    "9. Show stored messages");

            System.out.println(
                    "10. Quit");

            System.out.print("Choose option: ");

            String option =
                    sc.nextLine().trim();

            switch (option) {

                case "1":

                    List<String> pairs =
                            manager.listSentSenderRecipient();

                    if (pairs.isEmpty()) {

                        System.out.println(
                                "No sent messages.");

                    } else {

                        pairs.forEach(
                                System.out::println);
                    }

                    break;

                case "2":

                    Optional<Message> longest =
                            manager.getLongestStoredMessage();

                    System.out.println(
                            longest.map(
                                    Message::getContent)
                                    .orElse(
                                            "No stored messages."));

                    break;

                case "3":

                    System.out.print(
                            "Enter Message ID: ");

                    String id =
                            sc.nextLine().trim();

                    Optional<Message> found =
                            manager.findById(id);

                    if (found.isPresent()) {

                        System.out.println(
                                found.get().printMessage());

                    } else {

                        System.out.println(
                                "Message not found.");
                    }

                    break;

                case "4":

                    System.out.print(
                            "Enter recipient: ");

                    String recipient =
                            sc.nextLine().trim();

                    List<Message> messages =
                            manager.findByRecipient(
                                    recipient);

                    if (messages.isEmpty()) {

                        System.out.println(
                                "No messages found.");

                    } else {

                        messages.forEach(
                                System.out::println);
                    }

                    break;

                case "5":

                    System.out.print(
                            "Enter hash: ");

                    String hash =
                            sc.nextLine().trim();

                    boolean deleted =
                            manager.deleteByHash(hash);

                    if (deleted) {

                        System.out.println(
                                "Message deleted.");

                    } else {

                        System.out.println(
                                "Hash not found.");
                    }

                    break;

                case "6":

                    manager.displayReport();
                    break;

                case "7":

                    try {

                        manager.saveAllToFile(
                                "messages.txt");

                        System.out.println(
                                "Messages saved.");

                    } catch (IOException e) {

                        System.out.println(
                                "Error saving file.");
                    }

                    break;

                case "8":

                    try {

                        manager.loadFromFile(
                                "messages.txt");

                        System.out.println(
                                "Messages loaded successfully.");

                    } catch (IOException e) {

                        System.out.println(
                                "Error loading file.");
                    }

                    break;

                case "9":

                    if (manager.getStoredMessages().isEmpty()) {

                        System.out.println(
                                "No stored messages.");

                    } else {

                        manager.getStoredMessages()
                                .forEach(
                                        System.out::println);
                    }

                    break;

                case "10":

                    exit = true;
                    break;

                default:

                    System.out.println(
                            "Invalid option.");
            }
        }

        System.out.println(
                "\nTotal Messages: "
                        + manager.totalMessages());

        sc.close();
    }
}