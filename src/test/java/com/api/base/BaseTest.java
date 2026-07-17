package com.api.base;

import com.api.client.PlaywrightManager;
import com.api.pages.UserApi;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

/**
 * Every test class extends this one.
 *
 * It is responsible ONLY for setup/teardown (creating the Playwright
 * APIRequestContext once per suite, and closing it at the end) and for
 * exposing ready-to-use Page Object instances (like userApi) to subclasses.
 *
 * Test classes should never create a PlaywrightManager or UserApi
 * themselves - they just extend BaseTest and use the protected fields.
 */
public class BaseTest {

    private final PlaywrightManager playwrightManager = new PlaywrightManager();

    protected UserApi userApi;

    @BeforeSuite(alwaysRun = true)
    public void setUp() {
        playwrightManager.init();
        userApi = new UserApi(playwrightManager.getRequestContext());
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {
        playwrightManager.close();
    }
}
