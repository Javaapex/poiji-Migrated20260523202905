# Test Plan: Poiji Java Migration Project

---

## 1. Unit Test Inventory

### 1.1 Annotation Classes

| Class | Method/Element | Assertions |
|---|---|---|
| `DisableCellFormatXLS` | `value()` default | Assert default returns `true` |
| `DisableCellFormatXLS` | Retention policy | Assert `@Retention(RUNTIME)` is present via reflection |
| `DisableCellFormatXLS` | Target | Assert `@Target(FIELD)` is present |
| `ExcelCell` | `value()` | Assert column index is stored and returned correctly |
| `ExcelCell` | `mandatoryHeader()` default | Assert default returns `false` |
| `ExcelCell` | `mandatoryCell()` default | Assert default returns `false` |
| `ExcelCell` | Retention policy | Assert `@Retention(RUNTIME)` is present |
| `ExcelCell` | Target | Assert `@Target(FIELD)` is present |

```java
// Example Unit Test Skeleton
@Test
void disableCellFormatXLS_defaultValue_shouldBeTrue() throws Exception {
    DisableCellFormatXLS annotation = SampleModel.class
        .getDeclaredField("sampleField")
        .getAnnotation(DisableCellFormatXLS.class);
    assertTrue(annotation.value());
}

@Test
void excelCell_defaultMandatoryHeader_shouldBeFalse() throws Exception {
    ExcelCell annotation = SampleModel.class
        .getDeclaredField("mappedField")
        .getAnnotation(ExcelCell.class);
    assertFalse(annotation.mandatoryHeader());
    assertFalse(annotation.mandatoryCell());
}

@Test
void excelCell_columnIndex_shouldMatchDeclaredValue() throws Exception {
    ExcelCell annotation = SampleModel.class
        .getDeclaredField("mappedField")
        .getAnnotation(ExcelCell.class);
    assertEquals(2, annotation.value());
}
```

---

### 1.2 Core Binding Classes (`com.poiji.bind`)

| Class/Function | Assertions |
|---|---|
| `Poiji.fromExcel(File, Class)` | Returns non-null list; list size matches row count |
| `Poiji.fromExcel(InputStream, ExcelType, Class)` | Handles `.xls` and `.xlsx` correctly |
| `Poiji.fromExcel(File, Class, PoijiOptions)` | Custom options are applied (e.g., skip rows) |
| Cell-to-field mapping | `@ExcelCell(0)` maps to correct field value |
| Mandatory header enforcement | Throws exception when `mandatoryHeader=true` and header missing |
| Mandatory cell enforcement | Throws exception when `mandatoryCell=true` and cell is empty |
| `DisableCellFormatXLS` on field | Cell format is ignored for `.xls` when annotation present |

---

### 1.3 Configuration & Options (`com.poiji.config`, `com.poiji.option`)

| Class/Function | Assertions |
|---|---|
| `PoijiOptions.PoijiOptionsBuilder` | Builder produces valid `PoijiOptions` object |
| `PoijiOptions.sheetIndex()` | Correct sheet index is applied during parsing |
| `PoijiOptions.headerStart()` | Parsing begins at the correct row |
| `PoijiOptions.skip()` | Correct number of rows are skipped |
| `PoijiOptions.password()` | Password-protected files are opened correctly |

---

### 1.4 Exception Classes (`com.poiji.exception`)

| Class | Assertions |
|---|---|
| `PoijiException` | Is thrown with correct message on invalid input |
| `InvalidExcelFileExtension` | Thrown when unsupported file type is provided |
| `IllegalCastException` | Thrown when cell value cannot be cast to field type |

---

### 1.5 Parser & Utility (`com.poiji.parser`, `com.poiji.util`)

| Class/Function | Assertions |
|---|---|
| `Casting` utility | Correctly casts String → Integer, Double, Boolean, Date |
| `Casting` utility | Returns null/default on empty cell |
| `PoijiNumberFormat` | Number format patterns are applied correctly |
| Sheet name parser | Correct sheet is selected by name |

---

## 2. Automated Test Plan

### 2.1 Integration Tests

```
tests/
├── integration/
│   ├── XlsxParsingIntegrationTest.java
│   ├── XlsParsingIntegrationTest.java
│   ├── PasswordProtectedFileTest.java
│   ├── MultiSheetParsingTest.java
│   └── LargeFilePerformanceTest.java
```

| Test | Steps | Expected Result |
|---|---|---|
| Parse `.xlsx` file | Load sample `.xlsx` → call `Poiji.fromExcel()` | List of mapped objects returned; field values match cell values |
| Parse `.xls` file | Load sample `.xls` → call `Poiji.fromExcel()` | List of mapped objects returned; `.xls`-specific formatting handled |
| Parse with `InputStream` | Open file as stream → parse with `ExcelType.XLSX` | Same result as file-based parsing |
| Multi-sheet workbook | Specify `sheetIndex(1)` in options | Data from second sheet is returned |
| Password-protected file | Provide correct password in `PoijiOptions` | File parsed successfully |
| Password-protected file (wrong password) | Provide wrong password | `PoijiException` thrown |
| Skip rows | Set `skip(2)` in options | First two data rows are excluded from result |
| Mandatory header missing | Parse file with missing required header | `PoijiException` thrown with descriptive message |
| Mandatory cell missing | Parse row with empty mandatory cell | `PoijiException` thrown |

---

### 2.2 Regression