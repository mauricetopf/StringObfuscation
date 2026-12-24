package dev.jxstmaurice.stringobfuscation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringObfuscatorTest {

    @Test
    void roundTripPreservesString() {
        StringObfuscator obfuscator = new StringObfuscator(187, 67);

        String original = "https://www.youtube.com/watch?v=dQw4w9WgXcQ&list=RDdQw4w9WgXcQ&start_radio=1";
        int[][] encoded = obfuscator.encode(original);

        String decoded = obfuscator.decode(encoded[0], encoded[1]);

        assertEquals(original, decoded);
    }

    @Test
    void keysMustMatchForDecoding() {
        StringObfuscator encoder = new StringObfuscator(187, 67);
        StringObfuscator correct = new StringObfuscator(187, 67);
        StringObfuscator wrong = new StringObfuscator(10, 20);

        String original = "hello";
        int[][] encoded = encoder.encode(original);

        assertEquals(original, correct.decode(encoded[0], encoded[1]));
        assertNotEquals(original, wrong.decode(encoded[0], encoded[1]));
    }

    @Test
    void emptyStringRoundTrip() {
        StringObfuscator obfuscator = new StringObfuscator(1, 2);

        int[][] encoded = obfuscator.encode("");
        String decoded = obfuscator.decode(encoded[0], encoded[1]);

        assertEquals("", decoded);
    }

    @Test
    void nullInputThrows() {
        StringObfuscator obfuscator = new StringObfuscator(187, 67);

        assertThrows(NullPointerException.class, () -> obfuscator.encode(null));
    }
}
