package com.poiji.bind.mapping;

import org.apache.poi.xssf.model.StylesTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PoijiNumberFormatTest {

    private PoijiNumberFormat poijiNumberFormat;

    @Mock
    private StylesTable stylesTable;

    @BeforeEach
    void setUp() {
        poijiNumberFormat = new PoijiNumberFormat();
    }

    @Test
    void testPutAndGetNumberFormat_basicCase() {
        short index = 1;
        String fmt = "#,##0.00";
        poijiNumberFormat.putNumberFormat(index, fmt);
        String result = poijiNumberFormat.getNumberFormatAt(index);
        assertEquals("#,##0.00", result);
    }

    @Test
    void testPutAndGetNumberFormat_multipleEntries() {
        poijiNumberFormat.putNumberFormat((short) 1, "0.00");
        poijiNumberFormat.putNumberFormat((short) 2, "#,##0");
        poijiNumberFormat.putNumberFormat((short) 3, "yyyy-MM-dd");

        assertEquals("0.00", poijiNumberFormat.getNumberFormatAt((short) 1));
        assertEquals("#,##0", poijiNumberFormat.getNumberFormatAt((short) 2));
        assertEquals("yyyy-MM-dd", poijiNumberFormat.getNumberFormatAt((short) 3));
    }

    @Test
    void testGetNumberFormatAt_nonExistentKey_returnsNull() {
        String result = poijiNumberFormat.getNumberFormatAt((short) 99);
        assertNull(result);
    }

    @Test
    void testPutNumberFormat_overwritesExistingEntry() {
        short index = 5;
        poijiNumberFormat.putNumberFormat(index, "0.00");
        poijiNumberFormat.putNumberFormat(index, "#,##0.000");

        String result = poijiNumberFormat.getNumberFormatAt(index);
        assertEquals("#,##0.000", result);
    }

    @Test
    void testPutNumberFormat_withZeroIndex() {
        poijiNumberFormat.putNumberFormat((short) 0, "General");
        assertEquals("General", poijiNumberFormat.getNumberFormatAt((short) 0));
    }

    @Test
    void testPutNumberFormat_withNullFormat() {
        poijiNumberFormat.putNumberFormat((short) 10, null);
        assertNull(poijiNumberFormat.getNumberFormatAt((short) 10));
    }

    @Test
    void testPutNumberFormat_withEmptyStringFormat() {
        poijiNumberFormat.putNumberFormat((short) 7, "");
        assertEquals("", poijiNumberFormat.getNumberFormatAt((short) 7));
    }

    @Test
    void testGetNumberFormatAt_emptyMap_returnsNull() {
        assertNull(poijiNumberFormat.getNumberFormatAt((short) 1));
        assertNull(poijiNumberFormat.getNumberFormatAt((short) 0));
    }

    @Test
    void testOverrideExcelNumberFormats_callsStylesPutForEachEntry() {
        poijiNumberFormat.putNumberFormat((short) 1, "0.00");
        poijiNumberFormat.putNumberFormat((short) 2, "#,##0");

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 1, "0.00");
        verify(stylesTable, times(1)).putNumberFormat((short) 2, "#,##0");
        verifyNoMoreInteractions(stylesTable);
    }

    @Test
    void testOverrideExcelNumberFormats_emptyMap_noInteractionWithStyles() {
        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);
        verifyNoInteractions(stylesTable);
    }

    @Test
    void testOverrideExcelNumberFormats_singleEntry_callsStylesOnce() {
        poijiNumberFormat.putNumberFormat((short) 3, "yyyy-MM-dd");

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 3, "yyyy-MM-dd");
        verifyNoMoreInteractions(stylesTable);
    }

    @Test
    void testOverrideExcelNumberFormats_withNullFormat_stillCallsStyles() {
        poijiNumberFormat.putNumberFormat((short) 4, null);

        poijiNumberFormat.overrideExcelNumberFormats(stylesTable);

        verify(stylesTable, times(1)).putNumberFormat((short) 4, null);
    }

    @Test
    void testPutNumberFormat_maxShortValue() {
        short maxShort = Short.MAX_VALUE;
        poijiNumberFormat.putNumberFormat(maxShort, "MAX_FORMAT");
        assertEquals("MAX_FORMAT", poijiNumberFormat.getNumberFormatAt(maxShort));
    }

    @Test
    void testPutNumberFormat_negativeIndex() {
        short negIndex = -1;
        poijiNumberFormat.putNumberFormat(negIndex, "NEG_FORMAT");
        assertEquals("NEG_FORMAT", poijiNumberFormat.getNumberFormatAt(negIndex));
    }

    @Test
    void testOverrideExcelNumberFormats_