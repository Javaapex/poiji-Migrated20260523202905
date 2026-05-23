package com.poiji.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DefaultCastingErrorTest {

    @Test
    void testConstructorAndGetValue_withNonNullValue() {
        Exception ex = new RuntimeException("cast error");
        DefaultCastingError error = new DefaultCastingError("badValue", 0, "Sheet1", 2, 3, ex);
        assertEquals("badValue", error.getValue());
    }

    @Test
    void testGetValue_withNullValue() {
        DefaultCastingError error = new DefaultCastingError(null, null, "Sheet1", 0, 0, null);
        assertNull(error.getValue());
    }

    @Test
    void testGetValue_withEmptyString() {
        DefaultCastingError error = new DefaultCastingError("", 42, "Sheet2", 1, 1, null);
        assertEquals("", error.getValue());
    }

    @Test
    void testGetDefaultValue_withIntegerDefault() {
        DefaultCastingError error = new DefaultCastingError("abc", 99, "Sheet1", 0, 0, null);
        assertEquals(99, error.getDefaultValue());
    }

    @Test
    void testGetDefaultValue_withNullDefault() {
        DefaultCastingError error = new DefaultCastingError("abc", null, "Sheet1", 0, 0, null);
        assertNull(error.getDefaultValue());
    }

    @Test
    void testGetDefaultValue_withStringDefault() {
        DefaultCastingError error = new DefaultCastingError("xyz", "defaultStr", "Sheet3", 5, 5, null);
        assertEquals("defaultStr", error.getDefaultValue());
    }

    @Test
    void testGetSheetName_withValidName() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "MySheet", 1, 2, null);
        assertEquals("MySheet", error.getSheetName());
    }

    @Test
    void testGetSheetName_withNullSheetName() {
        DefaultCastingError error = new DefaultCastingError("val", 0, null, 1, 2, null);
        assertNull(error.getSheetName());
    }

    @Test
    void testGetSheetName_withEmptySheetName() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "", 1, 2, null);
        assertEquals("", error.getSheetName());
    }

    @Test
    void testGetRow_withPositiveRow() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 10, 3, null);
        assertEquals(10, error.getRow());
    }

    @Test
    void testGetRow_withZeroRow() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 0, 3, null);
        assertEquals(0, error.getRow());
    }

    @Test
    void testGetRow_withNegativeRow() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", -1, 3, null);
        assertEquals(-1, error.getRow());
    }

    @Test
    void testGetColumn_withPositiveColumn() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, 7, null);
        assertEquals(7, error.getColumn());
    }

    @Test
    void testGetColumn_withZeroColumn() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, 0, null);
        assertEquals(0, error.getColumn());
    }

    @Test
    void testGetColumn_withNegativeColumn() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, -5, null);
        assertEquals(-5, error.getColumn());
    }

    @Test
    void testGetException_withNonNullException() {
        Exception ex = new IllegalArgumentException("illegal");
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, 1, ex);
        assertSame(ex, error.getException());
        assertEquals("illegal", error.getException().getMessage());
    }

    @Test
    void testGetException_withNullException() {
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, 1, null);
        assertNull(error.getException());
    }

    @Test
    void testGetException_withCheckedException() {
        Exception ex = new Exception("checked exception");
        DefaultCastingError error = new DefaultCastingError("val", 0, "Sheet1", 1, 1, ex);
        assertNotNull(error.getException());
        assertEquals("checked exception", error.getException().getMessage());
    }

    @Test
    void testAllFieldsSetCorrectly() {
        Exception ex = new NumberFormatException("not a number");
        DefaultCastingError error = new DefaultCastingError("123abc", -1, "DataSheet", 5, 8, ex);

        assertEquals("123abc", error.getValue());
        assertEquals(-1, error.getDefaultValue());
        assertEquals("DataSheet", error.getSheetName());
        assertEquals(5, error.getRow());
        assertEquals(8, error.getColumn());
        assertSame(ex, error.getException());
    }

    @Test
    void testDefaultValueWithBooleanType() {
        DefaultCastingError error = new DefaultCastingError("notBool", false, "BoolSheet", 3, 2, null);
        assertEquals(false, error.getDefaultValue());
    }

    @Test
    void testDefaultValueWithDoubleType() {