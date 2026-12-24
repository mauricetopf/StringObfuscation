package dev.jxstmaurice.stringobfuscation;

import java.nio.charset.StandardCharsets;

/**
 * Public API for string obfuscation.
 *
 * <p>Usage:</p>
 * <pre>{@code
 * StringObfuscator obfuscator = StringObfuscator.withKeys(187, 67);
 *
 * int[][] encoded = obfuscator.encode("hello");
 * int[] d1 = encoded[0];
 * int[] d2 = encoded[1];
 *
 * String decoded = obfuscator.decode(d1, d2); // "hello"
 * }</pre>
 */
public final class StringObfuscator {

    private final int k1;
    private final int k2;

    /**
     * Creates an obfuscator with the given keys.
     *
     * @param k1 first key
     * @param k2 second key
     */
    public StringObfuscator(int k1, int k2) {
        this.k1 = k1;
        this.k2 = k2;
    }

    /**
     * Convenience factory method.
     *
     * @param k1 first key
     * @param k2 second key
     * @return a new {@link StringObfuscator} instance
     */
    public static StringObfuscator withKeys(int k1, int k2) {
        return new StringObfuscator(k1, k2);
    }

    /**
     * Encodes the input string into two integer arrays.
     *
     * @param input the string to encode (must not be null)
     * @return array of two arrays: {@code [0] = d1}, {@code [1] = d2}
     */
    public int[][] encode(String input) {
        return Obfuscation.encS(input, k1, k2);
    }

    /**
     * Decodes the two integer arrays back into the original string.
     *
     * @param d1 first array from {@link #encode(String)}
     * @param d2 second array from {@link #encode(String)}
     * @return the decoded string
     */
    public String decode(int[] d1, int[] d2) {
        return Obfuscation.decS(d1, d2, k1, k2);
    }

    /**
     * Returns the first key used for encoding and decoding.
     *
     * @return the first key
     */
    public int k1() {
        return k1;
    }

    /**
     * Returns the second key used for encoding and decoding.
     *
     * @return the second key
     */
    public int k2() {
        return k2;
    }}
