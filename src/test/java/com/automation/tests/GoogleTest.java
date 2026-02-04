package com.automation.tests;

import org.testng.annotations.Test;

import com.automation.base.BaseTest;
import com.automation.pages.GooglePage;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleSearch() throws Exception {

        GooglePage page = new GooglePage(driver);
        page.search("admin@weaversweb.academy");
        Thread.sleep(3000);
        page.searchPassword("12345678");
        Thread.sleep(3000);
        page.submitData();
        Thread.sleep(3000);
    }
}

