import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MessageManager implements Serializable {

    private final List<Message> sentMessages = new ArrayList<>();
    private final List<Message> storedMessages = new ArrayList<>();
    private final List<Message> disregardedMessages = new ArrayList<>();

    private final List<String> messageHashes = new ArrayList<>();
    private final List<String> messageIds = new ArrayList<>();

    public void addMessage(Message message) {

        messageHashes.add(message.getHash());
        messageIds.add(message.getId());

        switch (message.getFlag().toLowerCase()) {

            case "sent":
            case "send":
                sentMessages.add(message);
                break;

            case "stored":
            case "store":
                storedMessages.add(message);
                break;

            case "disregard":
            case "disregarded":
                disregardedMessages.add(message);
                break;

            default:
                storedMessages.add(message);
                break;
        }
    }

    public List<String> listSentSenderRecipient() {

        return sentMessages.stream()
                .map(m -> "Sender: "
                        + m.getSender()
                        + " | Recipient: "
                        + m.getRecipient())
                .collect(Collectors.toList());
    }

    public Optional<Message> getLongestStoredMessage() {

        return storedMessages.stream()
                .max(Comparator.comparingInt(
                        m -> m.getContent().length()));
    }

    public Optional<Message> findById(String id) {

        return streamAll()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public List<Message> findByRecipient(String recipient) {

        return streamAll()
                .filter(m -> m.getRecipient().equals(recipient))
                .collect(Collectors.toList());
    }

    public boolean deleteByHash(String hash) {

        boolean removed =
                removeFromList(sentMessages, hash)
                || removeFromList(storedMessages, hash)
                || removeFromList(disregardedMessages, hash);

        if (removed) {

            messageHashes.removeIf(
                    h -> h.equals(hash));
        }

        return removed;
    }

    private boolean removeFromList(
            List<Message> list,
            String hash) {

        return list.removeIf(
                m -> m.getHash().equals(hash));
    }

    private Stream<Message> streamAll() {

        return Stream.concat(
                Stream.concat(
                        sentMessages.stream(),
                        storedMessages.stream()),
                disregardedMessages.stream());
    }

    public int totalMessages() {

        return (int) streamAll().count();
    }

    public void displayReport() {

        System.out.println("\n===== MESSAGE REPORT =====");

        for (Message m : storedMessages) {

            System.out.println("--------------------------------");

            System.out.println(
                    "Message Hash: "
                    + m.getHash());

            System.out.println(
                    "Recipient: "
                    + m.getRecipient());

            System.out.println(
                    "Message: "
                    + m.getContent());

            System.out.println("--------------------------------");
        }
    }

    public void saveAllToFile(
            String filename)
            throws IOException {

        try (PrintWriter out =
                     new PrintWriter(
                             new FileWriter(filename))) {

            for (Message m :
                    streamAll().collect(Collectors.toList())) {

                out.println(
                        m.getSender() + "|"
                        + m.getRecipient() + "|"
                        + m.getContent() + "|"
                        + m.getFlag() + "|"
                        + m.getId() + "|"
                        + m.getHash());
            }
        }
    }

    public void loadFromFile(
            String filename)
            throws IOException {

        sentMessages.clear();
        storedMessages.clear();
        disregardedMessages.clear();
        messageHashes.clear();
        messageIds.clear();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts =
                        line.split("\\|");

                if (parts.length >= 6) {

                    Message m =
                            new Message(
                                    parts[0],
                                    parts[1],
                                    parts[2],
                                    parts[3]);

                    messageIds.add(parts[4]);
                    messageHashes.add(parts[5]);

                    switch (parts[3].toLowerCase()) {

                        case "sent":
                        case "send":
                            sentMessages.add(m);
                            break;

                        case "stored":
                        case "store":
                            storedMessages.add(m);
                            break;

                        case "disregard":
                        case "disregarded":
                            disregardedMessages.add(m);
                            break;

                        default:
                            storedMessages.add(m);
                            break;
                    }
                }
            }
        }
    }

    public List<Message> getSentMessages() {

        return Collections.unmodifiableList(
                sentMessages);
    }

    public List<Message> getStoredMessages() {

        return Collections.unmodifiableList(
                storedMessages);
    }

    public List<Message> getDisregardedMessages() {

        return Collections.unmodifiableList(
                disregardedMessages);
    }

    public List<String> getMessageHashes() {

        return Collections.unmodifiableList(
                messageHashes);
    }

    public List<String> getMessageIds() {

        return Collections.unmodifiableList(
                messageIds);
    }
}