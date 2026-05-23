package com.poiji.bind.mapping;

import com.poiji.annotation.ExcelCell;
import com.poiji.exception.PoijiException;
import com.poiji.option.PoijiOptions;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SheetUnmarshallerTest {

    @Mock
    private Sheet mockSheet;

    private PoijiOptions options;

    public static class SimpleModel {
        @ExcelCell(0)
        public String name;
    }

    @BeforeEach
    void setUp() {
        options = PoijiOptions.PoijiOptionsBuilder.settings().build();
    }

    @Test
    void testGetSheetNameReturnsEmpty() {
        when(mockSheet.getWorkbook()).thenReturn(mock(HSSFWorkbook.class));
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        Optional<String> result = unmarshaller.getSheetName(SimpleModel.class, options);
        assertNotNull(result);
        assertFalse(result.isPresent());
        assertEquals(Optional.empty(), result);
    }

    @Test
    void testGetSheetNameReturnsEmptyForAnyType() {
        when(mockSheet.getWorkbook()).thenReturn(mock(HSSFWorkbook.class));
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        Optional<String> result = unmarshaller.getSheetName(String.class, options);
        assertEquals(Optional.empty(), result);
    }

    @Test
    void testGetSheetNameReturnsEmptyWithNullType() {
        when(mockSheet.getWorkbook()).thenReturn(mock(HSSFWorkbook.class));
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        Optional<String> result = unmarshaller.getSheetName(null, options);
        assertEquals(Optional.empty(), result);
    }

    @Test
    void testUnmarshalThrowsPoijiExceptionForUnsupportedWorkbook() {
        Workbook unsupportedWorkbook = mock(Workbook.class);
        when(mockSheet.getWorkbook()).thenReturn(unsupportedWorkbook);

        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(mockSheet, options);
        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        PoijiException exception = assertThrows(PoijiException.class, () ->
                unmarshaller.unmarshal(SimpleModel.class, consumer));

        assertEquals("Workbook is not supported.", exception.getMessage());
    }

    @Test
    void testUnmarshalWithHSSFWorkbookDoesNotThrow() throws Exception {
        HSSFWorkbook hssfWorkbook = new HSSFWorkbook();
        Sheet realSheet = hssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        assertDoesNotThrow(() -> unmarshaller.unmarshal(SimpleModel.class, consumer));

        hssfWorkbook.close();
    }

    @Test
    void testUnmarshalWithXSSFWorkbookDoesNotThrow() throws Exception {
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook();
        Sheet realSheet = xssfWorkbook.createSheet("TestSheet");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        assertDoesNotThrow(() -> unmarshaller.unmarshal(SimpleModel.class, consumer));

        xssfWorkbook.close();
    }

    @Test
    void testUnmarshalWithHSSFWorkbookReadsRows() throws Exception {
        HSSFWorkbook hssfWorkbook = new HSSFWorkbook();
        Sheet realSheet = hssfWorkbook.createSheet("TestSheet");

        org.apache.poi.ss.usermodel.Row headerRow = realSheet.createRow(0);
        headerRow.createCell(0).setCellValue("name");

        org.apache.poi.ss.usermodel.Row dataRow = realSheet.createRow(1);
        dataRow.createCell(0).setCellValue("Alice");

        PoijiOptions opts = PoijiOptions.PoijiOptionsBuilder.settings().build();
        SheetUnmarshaller unmarshaller = new SheetUnmarshaller(realSheet, opts);

        List<SimpleModel> results = new ArrayList<>();
        Consumer<SimpleModel> consumer = results::add;

        unmarshaller.unmarshal(SimpleModel.class, consumer);

        assertFalse(results.isEmpty());
        assertEquals("Alice", results.get(