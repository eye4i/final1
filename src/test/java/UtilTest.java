import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.nwo.util.Util;

/**
 * A UtilTest class that tests the Util class
 * @author Ahmed El Mekkaoui
 */
public class UtilTest {

    // Test 1: toTitleCase

    @Test
    void testToTitleCase_Words() {
        Assertions.assertEquals("Yi", Util.toTitleCase("yi"));
        Assertions.assertEquals("Wang", Util.toTitleCase("WANG"));
        Assertions.assertEquals("A", Util.toTitleCase("a"));
        Assertions.assertEquals("Yi Wang", Util.toTitleCase("yI wANG"));
    }

    @Test
    void testToTitleCase_Sentence() {
        Assertions.assertEquals("Computer Science And Math",
                Util.toTitleCase("computer science and math"));
    }

    @Test
    void testToTitleCase_ExtraSpaces() {
        Assertions.assertEquals("Yi Wang", Util.toTitleCase("  yi   wang "));
    }

    @Test
    void testToTitleCase_NullAndEmpty() {
        Assertions.assertNull(Util.toTitleCase(null));
        Assertions.assertEquals("", Util.toTitleCase(""));
        Assertions.assertEquals("", Util.toTitleCase("   "));
    }
}
