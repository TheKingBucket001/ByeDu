package dev.byedu.input;

/** Fixed-width digest encoding without locale-sensitive formatters. */
final class Hex {
    private static final char[] DIGITS = "0123456789ABCDEF".toCharArray();

    private Hex() {
    }

    static String upper(byte[] value) {
        char[] result = new char[value.length * 2];
        for (int index = 0; index < value.length; index++) {
            int item = value[index] & 0xff;
            result[index * 2] = DIGITS[item >>> 4];
            result[index * 2 + 1] = DIGITS[item & 0x0f];
        }
        return new String(result);
    }
}
