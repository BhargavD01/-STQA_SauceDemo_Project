package com.stqa.tests;

import com.stqa.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserTest extends BaseTest {

    @Test
    public void verifyBrowserLaunch() {

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertTrue(
                title.contains("Swag Labs"),
                "Website title is incorrect!"
        );

        System.out.println("Browser test passed successfully!");

    }
}