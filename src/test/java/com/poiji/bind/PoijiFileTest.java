package com.poiji.bind;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiFileTest {

    @TempDir
    Path tempDir;

    private File realFile;

    @BeforeEach
    void setUp() throws Exception {
        realFile = tempDir.resolve("test.xlsx").toFile();
        realFile.createNewFile();
    }

    @Test
    void testFileReturnsExactSameInstance() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);
        File result = poijiFile.file();
        assertSame(realFile, result, "file() should return the exact same instance passed to constructor");
    }

    @Test
    void testFileReturnsCorrectFileName() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);
        File result = poijiFile.file();
        assertEquals("test.xlsx", result.getName(), "file() should return file with correct name");
    }

    @Test
    void testFileReturnsCorrectAbsolutePath() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);
        File result = poijiFile.file();
        assertEquals(realFile.getAbsolutePath(), result.getAbsolutePath(), "file() should return file with correct absolute path");
    }

    @Test
    void testFileWithNullReturnsNull() {
        PoijiFile<File> poijiFile = new PoijiFile<>(null);
        File result = poijiFile.file();
        assertNull(result, "file() should return null when constructed with null");
    }

    @Test
    void testFileWithSubclassOfFile() throws Exception {
        File subFile = new File(tempDir.toFile(), "subclass.xlsx") {
            @Override
            public String getName() {
                return "subclass.xlsx";
            }
        };
        subFile.createNewFile();

        PoijiFile<File> poijiFile = new PoijiFile<>(subFile);
        File result = poijiFile.file();
        assertSame(subFile, result, "file() should return the exact subclass instance");
        assertEquals("subclass.xlsx", result.getName());
    }

    @Test
    void testFileDoesNotMutateOriginal() throws Exception {
        File originalFile = tempDir.resolve("original.xlsx").toFile();
        originalFile.createNewFile();
        String originalPath = originalFile.getAbsolutePath();

        PoijiFile<File> poijiFile = new PoijiFile<>(originalFile);
        poijiFile.file();

        assertEquals(originalPath, originalFile.getAbsolutePath(), "file() should not mutate the original file reference");
    }

    @Test
    void testFileCalledMultipleTimesReturnsSameInstance() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);

        File first = poijiFile.file();
        File second = poijiFile.file();
        File third = poijiFile.file();

        assertSame(first, second, "Multiple calls to file() should return same instance");
        assertSame(second, third, "Multiple calls to file() should return same instance");
    }

    @Test
    void testFileWithDifferentFileInstances() throws Exception {
        File fileA = tempDir.resolve("fileA.xlsx").toFile();
        File fileB = tempDir.resolve("fileB.xlsx").toFile();
        fileA.createNewFile();
        fileB.createNewFile();

        PoijiFile<File> poijiFileA = new PoijiFile<>(fileA);
        PoijiFile<File> poijiFileB = new PoijiFile<>(fileB);

        assertNotSame(poijiFileA.file(), poijiFileB.file(), "Different PoijiFile instances should return different files");
        assertEquals("fileA.xlsx", poijiFileA.file().getName());
        assertEquals("fileB.xlsx", poijiFileB.file().getName());
    }

    @Test
    void testFileExistsAfterWrapping() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);
        File result = poijiFile.file();
        assertTrue(result.exists(), "Wrapped file should still exist on disk");
    }

    @Test
    void testFileIsReadableAfterWrapping() {
        PoijiFile<File> poijiFile = new PoijiFile<>(realFile);
        File result = poijiFile.file();
        assertTrue(result.canRead(), "Wrapped file should be readable");
    }
}