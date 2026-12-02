package com.foobnix.pdf.info.model;

import static org.junit.Assert.assertEquals;

import androidx.test.platform.app.InstrumentationRegistry;

import com.foobnix.model.AppProfile;

import org.junit.Before;
import org.junit.Test;

public class BookCSSAlignmentDeviceTest {

    @Before
    public void setUp() {
        AppProfile.init(InstrumentationRegistry.getInstrumentation().getTargetContext());
    }

    @Test
    public void justifyIsEmittedForTheReaderAndDocumentStyles() {
        final BookCSS css = new BookCSS();
        css.documentStyle = BookCSS.STYLES_DOC_AND_USER;
        css.textAlign = BookCSS.TEXT_ALIGN_JUSTIFY;

        assertEquals("text-align:justify;", css.textAlignRule());
    }

    @Test
    public void readerOnlyAlignmentWinsOverBookRules() {
        final BookCSS css = new BookCSS();
        css.documentStyle = BookCSS.STYLES_ONLY_USER;
        css.textAlign = BookCSS.TEXT_ALIGN_JUSTIFY;

        assertEquals("text-align:justify !important;", css.textAlignRule());
    }

    @Test
    public void theOtherAlignmentChoicesRemainDistinct() {
        final BookCSS css = new BookCSS();
        css.documentStyle = BookCSS.STYLES_DOC_AND_USER;

        css.textAlign = BookCSS.TEXT_ALIGN_LEFT;
        assertEquals("text-align:left;", css.textAlignRule());

        css.textAlign = BookCSS.TEXT_ALIGN_RIGHT;
        assertEquals("text-align:right;", css.textAlignRule());

        css.textAlign = BookCSS.TEXT_ALIGN_CENTER;
        assertEquals("text-align:center;", css.textAlignRule());
    }
}
