package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BooleanParserTest {

    private BooleanParser parser;

    @BeforeEach
    void setUp() {
        parser = new BooleanParser();
    }

    @Test
    void testParseTrueLowercase() {
        Boolean result = parser.parse("true");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueUppercase() {
        Boolean result = parser.parse("TRUE");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueMixedCase() {
        Boolean result = parser.parse("True");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueWithLeadingAndTrailingSpaces() {
        Boolean result = parser.parse("  true  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseTrueUppercaseWithSpaces() {
        Boolean result = parser.parse("  TRUE  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseFalseLowercase() {
        Boolean result = parser.parse("false");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseUppercase() {
        Boolean result = parser.parse("FALSE");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseMixedCase() {
        Boolean result = parser.parse("False");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseWithLeadingAndTrailingSpaces() {
        Boolean result = parser.parse("  false  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseFalseUppercaseWithSpaces() {
        Boolean result = parser.parse("  FALSE  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseOneReturnsTrueLibreOfficeCompatibility() {
        Boolean result = parser.parse("1");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseOneWithSpacesReturnsTrueLibreOfficeCompatibility() {
        Boolean result = parser.parse("  1  ");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseZeroReturnsFalseLibreOfficeCompatibility() {
        Boolean result = parser.parse("0");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseZeroWithSpacesReturnsFalseLibreOfficeCompatibility() {
        Boolean result = parser.parse("  0  ");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testParseInvalidValueThrowsBooleanParseException() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("yes")
        );
        assertTrue(exception.getMessage().contains("yes"));
    }

    @Test
    void testParseInvalidValueTwoThrowsBooleanParseException() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("2")
        );
        assertTrue(exception.getMessage().contains("2"));
    }

    @Test
    void testParseEmptyStringThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("")
        );
    }

    @Test
    void testParseWhitespaceOnlyStringThrowsBooleanParseException() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("   ")
        );
    }

    @Test
    void testParseNullThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> parser.parse(null)
        );
    }

    @Test
    void testParseRandomStringThrowsBooleanParseException() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("random")
        );
        assertEquals("Can't parse value to Boolean: random", exception.getMessage());
    }

    @Test
    void testBooleanParseExceptionMessageFormat() {
        BooleanParser.BooleanParseException exception = assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("invalid_value")
        );
        assertEquals("Can't parse value to Boolean: invalid_value", exception.getMessage());
    }

    @Test
    void testParseOneIsNotCaseInsensitive() {
        assertThrows(
                BooleanParser.BooleanParseException.class,
                () -> parser.parse("01")
        );
    }

    @Test
    void testParseTrueWithTabWhitespace() {
        Boolean result = parser.parse("\ttrue\t");
        assertEquals(Boolean.TRUE, result);
    }

    @Test
    void testParseFalseWithTabWhitespace() {
        Boolean result = parser.parse("\tfalse\t");
        assertEquals(Boolean.FALSE, result);
    }

    @Test
    void testBooleanParseExceptionIsRuntimeException() {
        BooleanParser.BooleanParseException exception = new BooleanParser.BooleanParseException("test");
        assertInstanceOf(RuntimeException.class, exception);
    }

    @