package com.poiji.parser;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class BigDecimalParserTest {

    private BigDecimalParser parser;
    private BigDecimalParser parserWithLocale;

    @BeforeEach
    void setUp() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        parser = new BigDecimalParser(decimalFormat);

        DecimalFormat decimalFormatDE = (DecimalFormat) NumberFormat.getInstance(Locale.GERMANY);
        parserWithLocale = new BigDecimalParser(decimalFormatDE);
    }

    @Test
    void testParseSimpleInteger() {
        BigDecimal result = parser.parse("123");
        assertNotNull(result);
        assertEquals(new BigDecimal("123"), result);
    }

    @Test
    void testParseDecimalValue() {
        BigDecimal result = parser.parse("123.45");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("123.45").compareTo(result));
    }

    @Test
    void testParseNegativeValue() {
        BigDecimal result = parser.parse("-99.99");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("-99.99").compareTo(result));
    }

    @Test
    void testParseZero() {
        BigDecimal result = parser.parse("0");
        assertNotNull(result);
        assertEquals(0, BigDecimal.ZERO.compareTo(result));
    }

    @Test
    void testParseLargeNumber() {
        BigDecimal result = parser.parse("1234567890.123456789");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1234567890.123456789").compareTo(result));
    }

    @Test
    void testParseWithThousandsSeparatorUS() {
        BigDecimal result = parser.parse("1,234,567.89");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1234567.89").compareTo(result));
    }

    @Test
    void testParseWithGermanLocaleDecimalComma() {
        BigDecimal result = parserWithLocale.parse("1.234,56");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1234.56").compareTo(result));
    }

    @Test
    void testParseReturnsActualBigDecimalType() {
        BigDecimal result = parser.parse("42.0");
        assertNotNull(result);
        assertInstanceOf(BigDecimal.class, result);
    }

    @Test
    void testParseSmallDecimal() {
        BigDecimal result = parser.parse("0.001");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("0.001").compareTo(result));
    }

    @Test
    void testParseNegativeDecimal() {
        BigDecimal result = parser.parse("-0.005");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("-0.005").compareTo(result));
    }

    @Test
    void testParseInvalidValueThrowsException() {
        assertThrows(Exception.class, () -> parser.parse("not_a_number"));
    }

    @Test
    void testParseNullThrowsException() {
        assertThrows(Exception.class, () -> parser.parse(null));
    }

    @Test
    void testParseEmptyStringThrowsException() {
        assertThrows(Exception.class, () -> parser.parse(""));
    }

    @Test
    void testParsePositiveWithPlusSign() {
        DecimalFormat df = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        df.setPositivePrefix("+");
        BigDecimalParser customParser = new BigDecimalParser(df);
        BigDecimal result = customParser.parse("+50.00");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("50.00").compareTo(result));
    }

    @Test
    void testParseWithCustomDecimalFormat() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setDecimalSeparator('.');
        symbols.setGroupingSeparator(',');
        DecimalFormat customFormat = new DecimalFormat("#,##0.##", symbols);
        BigDecimalParser customParser = new BigDecimalParser(customFormat);

        BigDecimal result = customParser.parse("9,999.99");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("9999.99").compareTo(result));
    }

    @Test
    void testParseIntegerOnlyNoDecimalPoint() {
        BigDecimal result = parser.parse("1000000");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("1000000").compareTo(result));
    }

    @Test
    void testParseHighPrecisionDecimal() {
        BigDecimal result = parser.parse("3.14159265358979");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("3.14159265358979").compareTo(result));
    }

    @Test
    void testParseNegativeLargeNumber() {
        BigDecimal result = parser.parse("-1,000,000.50");
        assertNotNull(result);
        assertEquals(0, new BigDecimal("-1000000.50").compareTo(result));
    }
}