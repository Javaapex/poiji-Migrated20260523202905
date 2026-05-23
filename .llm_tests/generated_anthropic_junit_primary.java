package com.poiji.bind.mapping;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PoijiDataFormatterTest {

    private PoijiOptions rawDataOptions;
    private PoijiOptions nonRawDataOptions;

    @BeforeEach
    void setUp() {
        rawDataOptions = PoijiOptions.PoijiOptionsBuilder.settings()
                .rawData(true)
                .build();

        nonRawDataOptions = PoijiOptions.PoijiOptionsBuilder.settings()
                .rawData(false)
                .build();
    }

    // formatIndex=0, formatString="" => not a date format
    // rawData=true => should return NumberToTextConverter.toText(value)

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_returnsNumberToText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        // formatIndex=0, formatString="" is not a date format
        String result = formatter.formatRawCellContents(12345.678, 0, "", false);
        // NumberToTextConverter.toText(12345.678) should be "12345.678"
        assertEquals("12345.678", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_integerValue_returnsNumberToText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(42.0, 0, "", false);
        // NumberToTextConverter.toText(42.0) => "42"
        assertEquals("42", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataFalse_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        // rawData=false => delegates to super.formatRawCellContents
        // formatIndex=0, formatString="" => super returns "0" or similar general format
        String result = formatter.formatRawCellContents(42.0, 0, "", false);
        // super DataFormatter with formatIndex=0 and empty string returns the number formatted
        assertNotNull(result);
        // Should not be the raw NumberToTextConverter output necessarily, but super handles it
        // The super with format "" and index 0 typically returns "42"
        assertEquals("42", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataFalse_decimalValue_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        String result = formatter.formatRawCellContents(12345.678, 0, "General", false);
        assertNotNull(result);
        // super with General format returns something like "12345.678"
        assertFalse(result.isEmpty());
    }

    @Test
    void formatRawCellContents_dateFormat_rawDataTrue_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        // Use a known date format index and string
        // formatIndex=14 is "m/d/yy" which is a date format
        String result = formatter.formatRawCellContents(44000.0, 14, "m/d/yy", false);
        // Even with rawData=true, date formats should delegate to super
        assertNotNull(result);
        assertFalse(result.isEmpty());
        // Should NOT be the raw number text "44000"
        assertNotEquals("44000", result);
    }

    @Test
    void formatRawCellContents_dateFormat_rawDataFalse_delegatesToSuper() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(nonRawDataOptions);
        // formatIndex=14 is "m/d/yy" which is a date format
        String result = formatter.formatRawCellContents(44000.0, 14, "m/d/yy", false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertNotEquals("44000", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_negativeValue_returnsNumberToText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(-99.5, 0, "", false);
        assertEquals("-99.5", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_zeroValue_returnsNumberToText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        String result = formatter.formatRawCellContents(0.0, 0, "", false);
        assertEquals("0", result);
    }

    @Test
    void formatRawCellContents_nonDateFormat_rawDataTrue_largeValue_returnsNumberToText() {
        PoijiDataFormatter formatter = new PoijiDataFormatter(rawDataOptions);
        double largeValue = 1234567890.123;
        String result = formatter.formatRawCellContents(largeValue, 0, "", false);
        assertNotNull(result);
        assertFalse(result.isEmpty());
        // Should match NumberToTextConverter output
        String expected = org.apache.poi.ss.util.NumberToTextConverter.toText(largeValue);