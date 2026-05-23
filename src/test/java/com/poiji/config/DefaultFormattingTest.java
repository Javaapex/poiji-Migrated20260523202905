package com.poiji.config;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.poiji.option.PoijiOptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DefaultFormattingTest {

    private DefaultFormatting defaultFormatting;

    @Mock
    private PoijiOptions options;

    @BeforeEach
    void setUp() {
        defaultFormatting = new DefaultFormatting();
    }

    @Test
    void testTransform_noOptionsApplied_returnsOriginalValue() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "HelloWorld");

        assertEquals("HelloWorld", result);
    }

    @Test
    void testTransform_caseInsensitiveTrue_returnsLowerCaseValue() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "HelloWorld");

        assertEquals("helloworld", result);
    }

    @Test
    void testTransform_ignoreWhitespacesTrue_returnsTrimmedValue() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  HelloWorld  ");

        assertEquals("HelloWorld", result);
    }

    @Test
    void testTransform_bothOptionsTrue_returnsLowerCaseAndTrimmedValue() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  HelloWorld  ");

        assertEquals("helloworld", result);
    }

    @Test
    void testTransform_caseInsensitiveWithMixedCase_returnsAllLowerCase() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "UPPERCASE");

        assertEquals("uppercase", result);
    }

    @Test
    void testTransform_ignoreWhitespacesWithOnlySpaces_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "     ");

        assertEquals("", result);
    }

    @Test
    void testTransform_emptyString_noOptionsApplied_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "");

        assertEquals("", result);
    }

    @Test
    void testTransform_emptyString_bothOptionsTrue_returnsEmptyString() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "");

        assertEquals("", result);
    }

    @Test
    void testTransform_valueWithInternalSpaces_ignoreWhitespacesTrue_doesNotRemoveInternalSpaces() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  Hello World  ");

        assertEquals("Hello World", result);
    }

    @Test
    void testTransform_valueWithInternalSpaces_bothOptionsTrue_lowerCaseAndTrimmed() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  Hello World  ");

        assertEquals("hello world", result);
    }

    @Test
    void testTransform_numericString_noOptionsApplied_returnsOriginal() {
        when(options.getCaseInsensitive()).thenReturn(false);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "12345");

        assertEquals("12345", result);
    }

    @Test
    void testTransform_numericString_caseInsensitiveTrue_returnsUnchanged() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(false);

        String result = defaultFormatting.transform(options, "12345");

        assertEquals("12345", result);
    }

    @Test
    void testTransform_specialCharacters_bothOptionsTrue_returnsLowerCaseAndTrimmed() {
        when(options.getCaseInsensitive()).thenReturn(true);
        when(options.getIgnoreWhitespaces()).thenReturn(true);

        String result = defaultFormatting.transform(options, "  Hello@World!  ");

        assertEquals("hello@world!", result);
    }

    @Test
    void testTransform_tabAndNewlineWhitespace_ignoreWhitespacesTrue_returnsTrimmed() {
        when