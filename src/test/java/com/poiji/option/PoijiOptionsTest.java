package com.poiji.option;

import com.poiji.bind.mapping.PoijiLogCellFormat;
import com.poiji.bind.mapping.PoijiNumberFormat;
import com.poiji.config.Casting;
import com.poiji.config.DefaultCasting;
import com.poiji.config.DefaultFormatting;
import com.poiji.config.Formatting;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiOptionsTest {

    private PoijiOptions defaultOptions;

    @BeforeEach
    void setUp() {
        defaultOptions = PoijiOptions.PoijiOptionsBuilder.settings().build();
    }

    // ---- skip ----

    @Test
    void testDefaultSkipIsZero() {
        assertEquals(0, defaultOptions.skip());
    }

    @Test
    void testSkipSetViaBuilder() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings(3).build();
        assertEquals(3, options.skip());
    }

    @Test
    void testSkipZeroExplicit() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings(0).build();
        assertEquals(0, options.skip());
    }

    // ---- limit ----

    @Test
    void testDefaultLimitIsZero() {
        assertEquals(0, defaultOptions.getLimit());
    }

    @Test
    void testSetLimitReturnsUpdatedValue() {
        defaultOptions.setLimit(100);
        assertEquals(100, defaultOptions.getLimit());
    }

    @Test
    void testSetLimitToZero() {
        defaultOptions.setLimit(0);
        assertEquals(0, defaultOptions.getLimit());
    }

    @Test
    void testSetLimitChaining() {
        PoijiOptions result = defaultOptions.setLimit(50);
        assertSame(defaultOptions, result);
        assertEquals(50, defaultOptions.getLimit());
    }

    // ---- sheetIndex ----

    @Test
    void testDefaultSheetIndexIsZero() {
        assertEquals(0, defaultOptions.sheetIndex());
    }

    @Test
    void testSheetIndexSetViaBuilder() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .sheetIndex(2)
                .build();
        assertEquals(2, options.sheetIndex());
    }

    // ---- password ----

    @Test
    void testDefaultPasswordIsNull() {
        assertNull(defaultOptions.getPassword());
    }

    @Test
    void testPasswordSetViaBuilder() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .password("secret")
                .build();
        assertEquals("secret", options.getPassword());
    }

    @Test
    void testPasswordNullViaBuilder() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .password(null)
                .build();
        assertNull(options.getPassword());
    }

    // ---- datePattern ----

    @Test
    void testDefaultDatePatternIsNotNull() {
        assertNotNull(defaultOptions.datePattern());
    }

    @Test
    void testDatePatternSetViaBuilder() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .datePattern("yyyy/MM/dd")
                .build();
        assertEquals("yyyy/MM/dd", options.datePattern());
    }

    // ---- dateFormatter ----

    @Test
    void testDefaultDateFormatterIsNotNull() {
        assertNotNull(defaultOptions.dateFormatter());
    }

    @Test
    void testDateFormatterSetViaBuilder() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .dateFormatter(formatter)
                .build();
        assertEquals(formatter, options.dateFormatter());
    }

    // ---- timeFormatter ----

    @Test
    void testDefaultTimeFormatterIsNotNull() {
        assertNotNull(defaultOptions.timeFormatter());
    }

    @Test
    void testTimeFormatterSetViaBuilder() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .timeFormatter(formatter)
                .build();
        assertEquals(formatter, options.timeFormatter());
    }

    // ---- dateTimeFormatter ----

    @Test
    void testDefaultDateTimeFormatterIsNotNull() {
        assertNotNull(defaultOptions.dateTimeFormatter());
    }

    @Test
    void testDateTimeFormatterSetViaBuilder() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .dateTimeFormatter(formatter)
                .build();
        assertEquals(formatter, options.dateTimeFormatter());
    }

    // ---- preferNullOverDefault ----

    @Test
    void testDefaultPreferNullOverDefaultIsFalse() {
        assertFalse(defaultOptions.preferNullOverDefault());
    }

    @Test
    void testPreferNullOverDefaultSetTrue() {
        PoijiOptions options = PoijiOptions.PoijiOptionsBuilder.settings()
                .preferNullOverDefault(true)
                .build();
        assertTrue(options.preferNullOverDefault());
    }

    @Test
    void testPreferNullOverDefaultSetFalse() {
        PoijiOptions options =