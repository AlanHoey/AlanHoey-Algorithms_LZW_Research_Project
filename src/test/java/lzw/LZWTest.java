package lzw;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class LZWTest {

    @Test
    void emptyString() {
        assertEquals(List.of(), LZW.compress(""));
        assertEquals("", LZW.decompress(List.of()));
    }

    @Test
    void singleCharacter() {
        assertEquals(List.of(65), LZW.compress("A"));
        assertEquals("A", LZW.decompress(List.of(65)));
    }

    @Test
    void repeatedCharacters() {
        assertEquals(List.of(97, 256, 97), LZW.compress("aaaa"));
        assertEquals("aaaa", LZW.decompress(List.of(97, 256, 97)));
    }

    @Test
    void tobeOrNotExample() {
        List<Integer> expected = List.of(
                84, 79, 66, 69, 79, 82, 78, 79, 84, 256, 258, 260, 265, 259, 261, 263);
        List<Integer> codes = LZW.compress("TOBEORNOTTOBEORTOBEORNOT");
        assertEquals(expected, codes);
        assertEquals("TOBEORNOTTOBEORTOBEORNOT", LZW.decompress(codes));
    }

    @Test
    void kwkwkCase() {
        List<Integer> codes = LZW.compress("aaaaaaa");
        assertEquals(List.of(97, 256, 257, 97), codes);
        assertEquals("aaaaaaa", LZW.decompress(codes));
    }

    @Test
    void roundTripLongString() {
        String text = "the quick brown fox jumps over the lazy dog. ".repeat(200);
        assertEquals(text, LZW.decompress(LZW.compress(text)));
    }

    @Test
    void invalidCodeThrows() {
        assertThrows(IllegalArgumentException.class, () -> LZW.decompress(List.of(65, 999)));
        assertThrows(IllegalArgumentException.class, () -> LZW.decompress(List.of(300)));
        assertThrows(IllegalArgumentException.class, () -> LZW.decompress(List.of(-1)));
    }

    @Test
    void characterOutOfRangeThrows() {
        assertThrows(IllegalArgumentException.class, () -> LZW.compress("a\u20AC"));
    }
}
