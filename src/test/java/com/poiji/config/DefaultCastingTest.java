package com.poiji.config;

import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class DefaultCastingTest {

    private DefaultCasting casting;
    private PoijiOptions defaultOptions;

    enum Color { RED, GREEN, BLUE }

    @BeforeEach
    void setUp() {
        casting = new DefaultCasting(true);
        defaultOptions = PoijiOptions.PoijiOptionsBuilder.settings().build();
    }

    // ---- primitiveBooleanValue ----

    @Test
    void primitiveBooleanValue_trueString_returnsTrue() {
        Boolean result = casting.primitiveBooleanValue("true", "Sheet1", 1, 1);
        assertTrue(result);
    }

    @Test
    void primitiveBooleanValue_falseString_returnsFalse() {
        Boolean result = casting.primitiveBooleanValue("false", "Sheet1", 1, 1);
        assertFalse(result);
    }

    @Test
    void primitiveBooleanValue_invalidString_returnsFalseDefault() {
        Boolean result = casting.primitiveBooleanValue("notabool", "Sheet1", 1, 1);
        assertFalse(result);
    }

    // ---- booleanValue ----

    @Test
    void booleanValue_trueString_returnsTrue() {
        Boolean result = casting.booleanValue("true", "Sheet1", 1, 1, defaultOptions);
        assertTrue(result);
    }

    @Test
    void booleanValue_invalidString_preferNullOverDefault_returnsNull() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings().preferNullOverDefault(true).build();
        Boolean result = casting.booleanValue("notabool", "Sheet1", 1, 1, options);
        assertNull(result);
    }

    @Test
    void booleanValue_invalidString_noPreferNull_returnsFalse() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings().preferNullOverDefault(false).build();
        Boolean result = casting.booleanValue("notabool", "Sheet1", 1, 1, options);
        assertFalse(result);
    }

    // ---- primitiveIntegerValue ----

    @Test
    void primitiveIntegerValue_validInt_returnsValue() {
        int result = casting.primitiveIntegerValue("42", "Sheet1", 1, 1);
        assertEquals(42, result);
    }

    @Test
    void primitiveIntegerValue_negativeInt_returnsValue() {
        int result = casting.primitiveIntegerValue("-7", "Sheet1", 1, 1);
        assertEquals(-7, result);
    }

    @Test
    void primitiveIntegerValue_invalidString_returnsZero() {
        int result = casting.primitiveIntegerValue("abc", "Sheet1", 1, 1);
        assertEquals(0, result);
    }

    @Test
    void primitiveIntegerValue_emptyString_returnsZero() {
        int result = casting.primitiveIntegerValue("", "Sheet1", 1, 1);
        assertEquals(0, result);
    }

    // ---- integerValue ----

    @Test
    void integerValue_validInt_returnsValue() {
        Integer result = casting.integerValue("100", "Sheet1", 1, 1, defaultOptions);
        assertEquals(100, result);
    }

    @Test
    void integerValue_invalidString_preferNullOverDefault_returnsNull() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings().preferNullOverDefault(true).build();
        Integer result = casting.integerValue("xyz", "Sheet1", 1, 1, options);
        assertNull(result);
    }

    @Test
    void integerValue_invalidString_noPreferNull_returnsZero() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings().preferNullOverDefault(false).build();
        Integer result = casting.integerValue("xyz", "Sheet1", 1, 1, options);
        assertEquals(0, result);
    }

    // ---- primitiveLongValue ----

    @Test
    void primitiveLongValue_validLong_returnsValue() {
        long result = casting.primitiveLongValue("9999999999", "Sheet1", 1, 1);
        assertEquals(9999999999L, result);
    }

    @Test
    void primitiveLongValue_invalidString_returnsZero() {
        long result = casting.primitiveLongValue("notlong", "Sheet1", 1, 1);
        assertEquals(0L, result);
    }

    @Test
    void primitiveLongValue_zero_returnsZero() {
        long result = casting.primitiveLongValue("0", "Sheet1", 1, 1);
        assertEquals(0L, result);
    }

    // ---- longValue ----

    @Test
    void longValue_validLong_returnsValue() {
        Long result = casting.longValue("123456789", "Sheet1", 1, 1, defaultOptions);
        assertEquals(123456789L, result);
    }

    @Test
    void longValue_invalidString_preferNullOverDefault_returnsNull() {