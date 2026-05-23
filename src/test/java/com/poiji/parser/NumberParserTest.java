package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class NumberParserTest {

    private NumberParser parserUS;
    private NumberParser parserDE;

    @BeforeEach
    void setUp() {
        parserUS = new NumberParser(NumberFormat.getInstance(Locale.US));
        parserDE = new NumberParser(NumberFormat.getInstance(Locale.GERMANY));
    }

    // --- parse(String) with valid integer strings ---

    @Test
    void testParseValidInteger() {
        Number result = parserUS.parse("42");
        assertNotNull(result);
        assertEquals(42L, result.longValue());
    }

    @Test
    void testParseValidNegativeInteger() {
        Number result = parserUS.parse("-100");
        assertNotNull(result);
        assertEquals(-100L, result.longValue());
    }

    @Test
    void testParseValidDecimal() {
        Number result = parserUS.parse("3.14");
        assertNotNull(result);
        assertEquals(3.14, result.doubleValue(), 0.0001);
    }

    @Test
    void testParseValidNegativeDecimal() {
        Number result = parserUS.parse("-2.718");
        assertNotNull(result);
        assertEquals(-2.718, result.doubleValue(), 0.0001);
    }

    @Test
    void testParseZero() {
        Number result = parserUS.parse("0");
        assertNotNull(result);
        assertEquals(0L, result.longValue());
    }

    @Test
    void testParseZeroDecimal() {
        Number result = parserUS.parse("0.0");
        assertNotNull(result);
        assertEquals(0.0, result.doubleValue(), 0.0001);
    }

    // --- parse(String) with grouped numbers ---

    @Test
    void testParseGroupedNumberUS() {
        Number result = parserUS.parse("1,000");
        assertNotNull(result);
        assertEquals(1000L, result.longValue());
    }

    @Test
    void testParseGroupedNumberWithDecimalUS() {
        Number result = parserUS.parse("1,000.50");
        assertNotNull(result);
        assertEquals(1000.50, result.doubleValue(), 0.0001);
    }

    // --- parse(String) with German locale ---

    @Test
    void testParseGermanDecimal() {
        Number result = parserDE.parse("3,14");
        assertNotNull(result);
        assertEquals(3.14, result.doubleValue(), 0.0001);
    }

    @Test
    void testParseGermanGroupedNumber() {
        Number result = parserDE.parse("1.000");
        assertNotNull(result);
        assertEquals(1000L, result.longValue());
    }

    // --- parse(String) with null input ---

    @Test
    void testParseNullThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(null));
    }

    // --- parse(String) with blank/empty input ---

    @Test
    void testParseEmptyStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(""));
    }

    @Test
    void testParseBlankStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("   "));
    }

    @Test
    void testParseSingleSpaceThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(" "));
    }

    // --- parse(String) with invalid/non-numeric input ---

    @Test
    void testParseAlphaStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("abc"));
    }

    @Test
    void testParseAlphanumericStringThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("12abc"));
    }

    @Test
    void testParseSpecialCharactersThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("!@#"));
    }

    @Test
    void testParsePartialNumberWithTrailingTextThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("123abc"));
    }

    @Test
    void testParseLeadingWhitespaceThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse(" 42"));
    }

    @Test
    void testParseTrailingWhitespaceThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> parserUS.parse("42 "));
    }

    // --- parse(String) with large numbers ---

    @Test
    void testParseLargeNumber() {
        Number result = parserUS.parse("1000000");
        assertNotNull(result);
        assertEquals(1000000L, result.longValue());
    }

    // --- parse(String) with custom NumberFormat ---

    @Test
    void testParseWithCustomDecimalFormat() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat customFormat = new DecimalFormat("#,##0.###", symbols);
        NumberParser customParser = new NumberParser(customFormat);