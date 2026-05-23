package com.poiji.bind;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class PoijiInputStreamTest {

    @Test
    void testStreamReturnsNonNullInputStream() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{1, 2, 3});
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertNotNull(result);
    }

    @Test
    void testStreamReturnsSameInstanceAsProvided() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{10, 20, 30});
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertSame(byteArrayInputStream, result);
    }

    @Test
    void testStreamReturnsCorrectDataFromInputStream() throws Exception {
        byte[] data = new byte[]{5, 6, 7, 8};
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(data);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);

        InputStream result = poijiInputStream.stream();

        byte[] readData = result.readAllBytes();
        assertArrayEquals(data, readData);
    }

    @Test
    void testStreamWithEmptyInputStream() throws Exception {
        ByteArrayInputStream emptyStream = new ByteArrayInputStream(new byte[0]);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(emptyStream);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertNotNull(result);
        assertEquals(0, result.available());
    }

    @Test
    void testStreamWithNullInputStream() {
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(null);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertNull(result);
    }

    @Test
    void testStreamReturnTypeIsCorrectSubtype() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{99});
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertInstanceOf(ByteArrayInputStream.class, result);
    }

    @Test
    void testStreamCalledMultipleTimesReturnsSameInstance() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new byte[]{1, 2, 3});
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(byteArrayInputStream);

        ByteArrayInputStream firstCall = poijiInputStream.stream();
        ByteArrayInputStream secondCall = poijiInputStream.stream();
        ByteArrayInputStream thirdCall = poijiInputStream.stream();

        assertSame(firstCall, secondCall);
        assertSame(secondCall, thirdCall);
    }

    @Test
    void testStreamWithLargeInputStream() throws Exception {
        byte[] largeData = new byte[10000];
        for (int i = 0; i < largeData.length; i++) {
            largeData[i] = (byte) (i % 256);
        }
        ByteArrayInputStream largeStream = new ByteArrayInputStream(largeData);
        PoijiInputStream<ByteArrayInputStream> poijiInputStream = new PoijiInputStream<>(largeStream);

        ByteArrayInputStream result = poijiInputStream.stream();

        assertNotNull(result);
        assertEquals(10000, result.available());
        byte[] readData = result.readAllBytes();
        assertArrayEquals(largeData, readData);
    }

    @Test
    void testStreamWithGenericInputStreamType() {
        InputStream inputStream = new ByteArrayInputStream(new byte[]{42});
        PoijiInputStream<InputStream> poijiInputStream = new PoijiInputStream<>(inputStream);

        InputStream result = poijiInputStream.stream();

        assertSame(inputStream, result);
        assertNotNull(result);
    }
}