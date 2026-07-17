package com.api.client;

import com.api.utils.ConfigReader;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;

import java.util.HashMap;
import java.util.Map;

/**
 * Owns the Playwright and APIRequestContext objects.
 *
 * Playwright's APIRequestContext is the object that actually sends HTTP
 * requests (GET/POST/PUT/DELETE) and is the piece we use for pure API
 * testing - no browser window is ever opened.
 *
 * This class is the ONLY place that creates/closes these expensive
 * objects, so lifecycle management stays in one spot.
 */
public class PlaywrightManager {

    private Playwright playwright;
    private APIRequestContext apiRequestContext;

    public void init() {
        playwright = Playwright.create();

        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", ConfigReader.get("api.key"));
        headers.put("Content-Type", "application/json");

        apiRequestContext = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(ConfigReader.get("base.url"))
                        .setExtraHTTPHeaders(headers)
        );

        // --- DEBUG LOGGING: prints exactly what config values are being used ---
        // Remove this block once your tests are passing reliably.
        String baseUrl = ConfigReader.get("base.url");
        String apiKey = ConfigReader.get("api.key");
        String maskedKey = apiKey.length() > 4
                ? apiKey.substring(0, 4) + "****"
                : "****";
        System.out.println("[DEBUG] base.url = " + baseUrl);
        System.out.println("[DEBUG] api.key  = " + maskedKey + " (length=" + apiKey.length() + ")");
    }

    public APIRequestContext getRequestContext() {
        if (apiRequestContext == null) {
            throw new IllegalStateException("PlaywrightManager.init() must be called before use");
        }
        return apiRequestContext;
    }

    public void close() {
        if (apiRequestContext != null) {
            apiRequestContext.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
