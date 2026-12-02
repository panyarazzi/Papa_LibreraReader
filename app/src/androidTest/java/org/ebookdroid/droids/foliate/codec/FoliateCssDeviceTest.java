package org.ebookdroid.droids.foliate.codec;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import androidx.test.platform.app.InstrumentationRegistry;

import com.foobnix.model.AppProfile;

import org.junit.Before;
import org.junit.Test;

public class FoliateCssDeviceTest {

    @Before
    public void setUp() {
        AppProfile.init(InstrumentationRegistry.getInstrumentation().getTargetContext());
    }

    @Test
    public void browserTranslationKeepsThaiJustifyAndPublisherCss() {
        final String bookCss = "body, div, p, span{font-size:medium !important;"
                + "text-align:justify;}"
                + "@page { margin: 1em; }"
                + "body, div, p{line-height:1.5em !important;}"
                + "p.publisher-note{text-align:left !important;}";

        final String browserCss = FoliateCss.transform(bookCss);

        assertTrue("the reader's Thai Justify rule survives translation",
                browserCss.contains("text-align:justify;"));
        assertTrue("publisher-specific CSS is retained",
                browserCss.contains("p.publisher-note{text-align:left !important;}"));
        assertFalse("the browser does not receive MuPDF's @page block",
                browserCss.contains("@page"));
        assertFalse("the MuPDF font-size flattening rule is removed",
                browserCss.contains("font-size:medium !important;"));
        assertTrue("line height becomes an inherited factor for browser layout",
                browserCss.contains("body, div, p{line-height:1.5 !important;}"));
    }

    @Test
    public void nullBookCssStillReturnsMandatoryBrowserOverrides() {
        final String browserCss = FoliateCss.transform(null);

        assertTrue(browserCss.contains("hyphens:manual !important;"));
        assertTrue(browserCss.contains("html,body{margin:0 !important;padding:0 !important;}"));
    }
}
