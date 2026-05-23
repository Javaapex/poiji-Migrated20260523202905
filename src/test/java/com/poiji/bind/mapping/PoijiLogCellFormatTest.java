package com.poiji.bind.mapping;

import org.apache.poi.ss.util.CellAddress;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiLogCellFormatTest {

    private PoijiLogCellFormat poijiLogCellFormat;

    @BeforeEach
    void setUp() {
        poijiLogCellFormat = new PoijiLogCellFormat();
    }

    @Test
    void testFormatsInitiallyEmpty() {
        List<PoijiLogCellFormat.InternalCellFormat> formats = poijiLogCellFormat.formats();
        assertNotNull(formats);
        assertEquals(0, formats.size());
    }

    @Test
    void testFormatsReturnsSameListInstance() {
        List<PoijiLogCellFormat.InternalCellFormat> formats1 = poijiLogCellFormat.formats();
        List<PoijiLogCellFormat.InternalCellFormat> formats2 = poijiLogCellFormat.formats();
        assertSame(formats1, formats2);
    }

    @Test
    void testAddFormatIncreasesListSize() {
        CellAddress cellAddress = new CellAddress("A1");
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, "General", "STRING", "Normal");
        assertEquals(1, poijiLogCellFormat.formats().size());
    }

    @Test
    void testAddFormatMultipleTimesIncreasesListSizeCorrectly() {
        CellAddress cellAddress1 = new CellAddress("A1");
        CellAddress cellAddress2 = new CellAddress("B2");
        CellAddress cellAddress3 = new CellAddress("C3");

        poijiLogCellFormat.addFormat(cellAddress1, (short) 1, "General", "STRING", "Normal");
        poijiLogCellFormat.addFormat(cellAddress2, (short) 2, "0.00", "NUMERIC", "Currency");
        poijiLogCellFormat.addFormat(cellAddress3, (short) 3, "dd/MM/yyyy", "DATE", "DateStyle");

        assertEquals(3, poijiLogCellFormat.formats().size());
    }

    @Test
    void testAddFormatStoresCellAddressCorrectly() {
        CellAddress cellAddress = new CellAddress("B3");
        poijiLogCellFormat.addFormat(cellAddress, (short) 5, "0.00", "NUMERIC", "CurrencyStyle");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(cellAddress, format.getCellAddress());
    }

    @Test
    void testAddFormatStoresFormatIndexCorrectly() {
        CellAddress cellAddress = new CellAddress("A1");
        short expectedIndex = 42;
        poijiLogCellFormat.addFormat(cellAddress, expectedIndex, "General", "STRING", "Normal");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedIndex, format.getFormatIndex());
    }

    @Test
    void testAddFormatStoresFormatStringCorrectly() {
        CellAddress cellAddress = new CellAddress("A1");
        String expectedFormatString = "dd/MM/yyyy";
        poijiLogCellFormat.addFormat(cellAddress, (short) 1, expectedFormatString, "DATE", "DateStyle");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedFormatString, format.getFormatString());
    }

    @Test
    void testAddFormatStoresCellTypeCorrectly() {
        CellAddress cellAddress = new CellAddress("A1");
        String expectedCellType = "BOOLEAN";
        poijiLogCellFormat.addFormat(cellAddress, (short) 0, "General", expectedCellType, "Normal");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedCellType, format.getCellType());
    }

    @Test
    void testAddFormatStoresCellStyleStrCorrectly() {
        CellAddress cellAddress = new CellAddress("A1");
        String expectedCellStyleStr = "HeaderStyle";
        poijiLogCellFormat.addFormat(cellAddress, (short) 3, "General", "STRING", expectedCellStyleStr);

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertEquals(expectedCellStyleStr, format.getCellStypeStr());
    }

    @Test
    void testAddFormatWithNullCellAddress() {
        poijiLogCellFormat.addFormat(null, (short) 0, "General", "STRING", "Normal");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertNull(format.getCellAddress());
    }

    @Test
    void testAddFormatWithNullFormatString() {
        CellAddress cellAddress = new CellAddress("A1");
        poijiLogCellFormat.addFormat(cellAddress, (short) 0, null, "STRING", "Normal");

        PoijiLogCellFormat.InternalCellFormat format = poijiLogCellFormat.formats().get(0);
        assertNull(format.getFormatString());
    }

    @Test
    void testAddFormatWithNullCellType() {
        CellAddress cellAddress = new CellAddress("A1");