import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.UUID;

public class Message {

    private final String id;
    private final String hash;
    private final String sender;
    private final String recipient;
    private final String content;
    private final String flag;
    private final long createdAt;

    public Message(String sender,
                   String recipient,
                   String content,
                   String flag) {

        this.id = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10);

        this.sender = sender;
        this.recipient = recipient;
        this.content = content;
        this.flag = flag;
        this.createdAt = Instant.now().toEpochMilli();

        this.hash = createMessageHash();
    }

    public Message() {

        this.id = "";
        this.hash = "";
        this.sender = "";
        this.recipient = "";
        this.content = "";
        this.flag = "";
        this.createdAt = Instant.now().toEpochMilli();
    }

    public boolean isContentLengthOk() {

        return content != null
                && content.length() <= 250;
    }

    public boolean isRecipientValid() {

        return recipient != null
                && recipient.matches("(\\+27|0)\\d{9}");
    }

    private String createMessageHash() {

        try {

            MessageDigest md =
                    MessageDigest.getInstance("SHA-256");

            String value =
                    id + "|"
                    + sender + "|"
                    + recipient + "|"
                    + content;

            byte[] bytes =
                    md.digest(value.getBytes());

            StringBuilder sb =
                    new StringBuilder();

            for (byte b : bytes) {

                String hex =
                        Integer.toHexString(0xff & b);

                if (hex.length() == 1) {
                    sb.append('0');
                }

                sb.append(hex);
            }

            return sb.toString();

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(e);
        }
    }

    public String getId() {
        return id;
    }

    public String getHash() {
        return hash;
    }

    public String getSender() {
        return sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getContent() {
        return content;
    }

    public String getFlag() {
        return flag;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String printMessage() {

        return "Message ID: " + id
                + "\nHash: " + hash
                + "\nSender: " + sender
                + "\nRecipient: " + recipient
                + "\nMessage: " + content
                + "\nFlag: " + flag;
    }

    @Override
    public String toString() {

        return "Message{"
                + "id='" + id + '\''
                + ", hash='" + hash + '\''
                + ", sender='" + sender + '\''
                + ", recipient='" + recipient + '\''
                + ", flag='" + flag + '\''
                + ", content='" + content + '\''
                + '}';
    }
}