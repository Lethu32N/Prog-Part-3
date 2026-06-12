package quickchat;

import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class MessageTest {

    private Message message;
    private MessageManager manager;

    @Before
    public void setUp() {

        manager = new MessageManager();

        message = new Message(
                "a_b",
                "0659269850",
                "Hi",
                "Sent"
        );
    }

    @Test
    public void testRecipientValid() {

        Message m1 = new Message(
                "a_b",
                "0659269850",
                "Hello",
                "Sent"
        );

        assertTrue(m1.isRecipientValid());

        Message m2 = new Message(
                "a_b",
                "123456",
                "Hello",
                "Sent"
        );

        assertFalse(m2.isRecipientValid());
    }

    @Test
    public void testContentLengthOk() {

        Message m1 = new Message(
                "a_b",
                "0659269850",
                "Short message",
                "Sent"
        );

        assertTrue(m1.isContentLengthOk());

        String longContent =
                new String(new char[300]).replace('\0', 'a');

        Message m2 = new Message(
                "a_b",
                "0659269850",
                longContent,
                "Sent"
        );

        assertFalse(m2.isContentLengthOk());
    }

    @Test
    public void testMessageHashAndIdNotNull() {

        assertNotNull(message.getId());
        assertNotNull(message.getHash());
    }

    @Test
    public void testAddSentMessage() {

        manager.addMessage(message);

        assertEquals(
                1,
                manager.getSentMessages().size()
        );
    }

    @Test
    public void testAddStoredMessage() {

        Message stored = new Message(
                "a_b",
                "+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "Stored"
        );

        manager.addMessage(stored);

        assertEquals(
                1,
                manager.getStoredMessages().size()
        );
    }

    @Test
    public void testLongestStoredMessage() {

        Message m1 = new Message(
                "a_b",
                "+27838884567",
                "Hi",
                "Stored"
        );

        Message m2 = new Message(
                "a_b",
                "+27838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "Stored"
        );

        manager.addMessage(m1);
        manager.addMessage(m2);

        Optional<Message> longest =
                manager.getLongestStoredMessage();

        assertTrue(longest.isPresent());

        assertEquals(
                "Where are you? You are late! I have asked you to be on time.",
                longest.get().getContent()
        );
    }

    @Test
    public void testFindByRecipient() {

        Message m = new Message(
                "a_b",
                "+27838884567",
                "Ok, I am leaving without you.",
                "Stored"
        );

        manager.addMessage(m);

        List<Message> results =
                manager.findByRecipient("+27838884567");

        assertEquals(1, results.size());
    }

    @Test
    public void testFindById() {

        manager.addMessage(message);

        Optional<Message> found =
                manager.findById(message.getId());

        assertTrue(found.isPresent());

        assertEquals(
                message.getId(),
                found.get().getId()
        );
    }

    @Test
    public void testDeleteByHash() {

        Message m = new Message(
                "a_b",
                "+27838884567",
                "Delete me",
                "Stored"
        );

        manager.addMessage(m);

        boolean deleted =
                manager.deleteByHash(m.getHash());

        assertTrue(deleted);
    }

    @Test
    public void testMessageHashStored() {

        manager.addMessage(message);

        assertTrue(
                manager.getMessageHashes()
                        .contains(message.getHash())
        );
    }

    @Test
    public void testMessageIdStored() {

        manager.addMessage(message);

        assertTrue(
                manager.getMessageIds()
                        .contains(message.getId())
        );
    }

    @Test
    public void testTotalMessages() {

        manager.addMessage(
                new Message(
                        "a_b",
                        "0659269850",
                        "Message 1",
                        "Sent"
                )
        );

        manager.addMessage(
                new Message(
                        "a_b",
                        "0659269850",
                        "Message 2",
                        "Stored"
                )
        );

        assertEquals(
                2,
                manager.totalMessages()
        );
    }

    @Test
    public void testPrintMessage() {

        String output =
                message.printMessage();

        assertNotNull(output);

        assertTrue(
                output.contains("Message ID")
        );

        assertTrue(
                output.contains("Recipient")
        );
    }
}