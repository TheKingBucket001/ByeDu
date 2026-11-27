package dev.byedu.input;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import static org.junit.Assert.assertEquals;

public final class HexTest {
    @Test
    public void preservesLeadingZerosHighBitsAndEmptyInput() {
        assertEquals("", Hex.upper(new byte[0]));
        assertEquals("00010F107F80FEFF", Hex.upper(new byte[] {
                0, 1, 15, 16, 127, (byte) 128, (byte) 254, (byte) 255
        }));
    }

    @Test
    public void matchesStandardSha256Vectors() throws Exception {
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        assertEquals("E3B0C44298FC1C149AFBF4C8996FB92427AE41E4649B934CA495991B7852B855",
                Hex.upper(sha256.digest(new byte[0])));
        assertEquals("BA7816BF8F01CFEA414140DE5DAE2223B00361A396177A9CB410FF61F20015AD",
                Hex.upper(sha256.digest("abc".getBytes(StandardCharsets.US_ASCII))));
    }
}
