package quickchat;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuickChatAppTest {

    private MessageManager manager;

    @Before
    public void setUp() {

        manager = new MessageManager();
    }

    @Test
    public void testValidUsername() {

        assertTrue(
                Login.checkUserName("a_b")
        );
    }

    @Test
    public void testInvalidUsername() {

        assertFalse(
                Login.checkUserName("abc")
        );

        assertFalse(
                Login.checkUserName("abcdef")
        );

        assertFalse(
                Login.checkUserName("abcdef_")
        );
    }

    @Test
    public void testValidPassword() {

        assertTrue(
                Login.checkPasswordComplexity(
                        "Abcdef!1")
        );
    }

    @Test
    public void testInvalidPassword() {

        assertFalse(
                Login.checkPasswordComplexity(
                        "abcdef")
        );

        assertFalse(
                Login.checkPasswordComplexity(
                        "ABCDEFGH")
        );

        assertFalse(
                Login.checkPasswordComplexity(
                        "Abcdefgh")
        );

        assertFalse(
                Login.checkPasswordComplexity(
                        "abcdefg1!")
        );
    }

    @Test
    public void testValidPhoneNumber() {

        assertTrue(
                Login.checkPhoneNumber(
                        "0673308356")
        );

        assertTrue(
                Login.checkPhoneNumber(
                        "+27673308356")
        );
    }

    @Test
    public void testInvalidPhoneNumber() {

        assertFalse(
                Login.checkPhoneNumber(
                        "123456789")
        );

        assertFalse(
                Login.checkPhoneNumber(
                        "+1234567890")
        );

        assertFalse(
                Login.checkPhoneNumber(
                        "abcdefghij")
        );
    }

    @Test
    public void testRegisterUserSuccess() {

        String result =
                Login.registerUser(
                        "a_b",
                        "Abcdef!1",
                        "+27673308356"
                );

        assertEquals(
                "User has been registered successfully.",
                result
        );
    }

    @Test
    public void testRegisterUserInvalidUsername() {

        String result =
                Login.registerUser(
                        "abcdef",
                        "Abcdef!1",
                        "+27673308356"
                );

        assertTrue(
                result.contains("Username")
        );
    }

    @Test
    public void testRegisterUserInvalidPassword() {

        String result =
                Login.registerUser(
                        "a_b",
                        "password",
                        "+27673308356"
                );

        assertTrue(
                result.contains("Password")
        );
    }

    @Test
    public void testRegisterUserInvalidPhone() {

        String result =
                Login.registerUser(
                        "a_b",
                        "Abcdef!1",
                        "123456"
                );

        assertTrue(
                result.contains("Cell")
        );
    }

    @Test
    public void testLoginSuccess() {

        boolean result =
                Login.loginUser(
                        "a_b",
                        "Abcdef!1",
                        "a_b",
                        "Abcdef!1"
                );

        assertTrue(result);
    }

    @Test
    public void testLoginFailure() {

        boolean result =
                Login.loginUser(
                        "a_b",
                        "Abcdef!1",
                        "wrong",
                        "wrong"
                );

        assertFalse(result);
    }

    @Test
    public void testReturnLoginStatusSuccess() {

        String status =
                Login.returnLoginStatus(
                        true,
                        "a_b"
                );

        assertTrue(
                status.contains("Welcome")
        );
    }

    @Test
    public void testReturnLoginStatusFailure() {

        String status =
                Login.returnLoginStatus(
                        false,
                        "a_b"
                );

        assertEquals(
                "Username or password incorrect, please try again.",
                status
        );
    }

    @Test
    public void testAddMessagesToArrays() {

        manager.addMessage(
                new Message(
                        "a_b",
                        "+27834557896",
                        "Did you get the cake?",
                        "Sent"
                )
        );

        manager.addMessage(
                new Message(
                        "a_b",
                        "+27838884567",
                        "Where are you? You are late! I have asked you to be on time.",
                        "Stored"
                )
        );

        manager.addMessage(
                new Message(
                        "a_b",
                        "+27834484567",
                        "Yohoooo, I am at your gate.",
                        "Disregard"
                )
        );

        assertEquals(
                1,
                manager.getSentMessages().size()
        );

        assertEquals(
                1,
                manager.getStoredMessages().size()
        );

        assertEquals(
                1,
                manager.getDisregardedMessages().size()
        );
    }

    @Test
    public void testMessageHashesStored() {

        Message message =
                new Message(
                        "a_b",
                        "+27834557896",
                        "Did you get the cake?",
                        "Sent"
                );

        manager.addMessage(message);

        assertTrue(
                manager.getMessageHashes()
                        .contains(message.getHash())
        );
    }

    @Test
    public void testMessageIdsStored() {

        Message message =
                new Message(
                        "a_b",
                        "+27834557896",
                        "Did you get the cake?",
                        "Sent"
                );

        manager.addMessage(message);

        assertTrue(
                manager.getMessageIds()
                        .contains(message.getId())
        );
    }
}