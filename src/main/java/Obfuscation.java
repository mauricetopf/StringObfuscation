import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Obfuscation {
    /**
     * Demonstrates string obfuscation via encoding and decoding
     */
    public static void main(String[] args) {
        int k1 = 187;
        int k2 = 67;

        String original = "https://www.youtube.com/watch?v=dQw4w9WgXcQ&list=RDdQw4w9WgXcQ&start_radio=1";
        int[][] enc = encS(original, k1, k2);

        System.out.println(Arrays.toString(enc[0]));
        System.out.println(Arrays.toString(enc[1]));

        String decoded = decS(enc[0], enc[1], k1, k2);
        System.out.println(decoded);
    }


    /**
     * Encodes input string into two integer arrays
     */
    public static int[][] encS(String input, int k1, int k2) {
        byte[] chars = input.getBytes(StandardCharsets.UTF_8);
        int len = chars.length;

        int[] pixels = new int[len];

        int[] config = new int[256];
        for (int i = 0; i < 256; i++)
            config[i] = (i * 47 + 131) % 256;

        int[] texture = new int[256];
        for (int i = 0; i < 256; i++)
            texture[config[i]] = i;

        int[] invTexture = new int[256];
        for (int i = 0; i < 256; i++)
            invTexture[texture[i]] = i;

        int velocity = k1;

        for (int idx = 0; idx < len; idx++) {
            velocity = (velocity * 31 + idx * 17) % 256;
            int offset = (k1 + velocity + idx * 7) % 256;

            int gamma = (chars[idx] ^ offset ^ k2) & 0xFF;
            int color = invTexture[gamma];

            int angle = (idx * 3 + k2) % 8;
            int brightness = ((color << angle) | (color >> (8 - angle))) & 0xFF;

            int prev = (idx > 0) ? pixels[idx - 1] : k1;
            pixels[idx] = brightness ^ prev;
        }

        // split into d1 / d2
        int[] d1 = new int[(len + 1) / 2];
        int[] d2 = new int[len / 2];

        for (int i = 0; i < len; i++) {
            if ((i & 1) == 0) d1[i / 2] = pixels[i];
            else d2[i / 2] = pixels[i];
        }

        return new int[][]{d1, d2};
    }

    /**
     * Decodes pixel arrays into string using keys
     */
    public static String decS(int[] d1, int[] d2, int k1, int k2) {
        int width = d1.length + d2.length;
        int[] pixels = new int[width];

        for (int i = 0; i < d1.length; i++)
            pixels[i * 2] = d1[i];
        for (int i = 0; i < d2.length; i++)
            pixels[i * 2 + 1] = d2[i];

        int[] config = new int[256];
        for (int i = 0; i < 256; i++)
            config[i] = (i * 47 + 131) % 256;

        int[] texture = new int[256];
        for (int i = 0; i < 256; i++)
            texture[config[i]] = i;

        StringBuilder result = new StringBuilder();
        int velocity = k1;

        for (int idx = 0; idx < pixels.length; idx++) {
            velocity = (velocity * 31 + idx * 17) % 256;
            int offset = (k1 + velocity + idx * 7) % 256;

            int brightness = pixels[idx];
            brightness ^= (idx > 0 ? pixels[idx - 1] : k1);

            int angle = (idx * 3 + k2) % 8;
            int color = ((brightness >> angle) | (brightness << (8 - angle))) & 0xFF;

            int gamma = texture[color];
            char c = (char) (gamma ^ offset ^ k2);
            result.append(c);
        }
        return result.toString();
    }

}
