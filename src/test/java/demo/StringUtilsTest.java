package demo;

import org.junit.Test;
import static org.junit.Assert.*;

public class StringUtilsTest {

    @Test
    public void testValidEmails() {
        assertTrue(StringUtils.isValidEmail("test@example.com"));
        assertTrue(StringUtils.isValidEmail("user.name@domain.com"));
    }

    @Test
    public void testInvalidEmails() {
        assertFalse(StringUtils.isValidEmail(null));
        assertFalse(StringUtils.isValidEmail(""));
        assertFalse(StringUtils.isValidEmail("missing@"));
        assertFalse(StringUtils.isValidEmail("@nodomain.com"));
        assertFalse(StringUtils.isValidEmail("no-at-sign"));
    }

    @Test
    public void testEdgeCaseEmail() {
        assertTrue(StringUtils.isValidEmail("a@b.co"));
    }
}
