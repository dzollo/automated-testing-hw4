package com.dzollo.hw4.pages;

import com.dzollo.hw4.elements.Button;
import com.dzollo.hw4.elements.FlashBanner;
import com.dzollo.hw4.model.FlashMessage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SecureAreaPage extends BasePage<SecureAreaPage> {
    private static final String PATH = "/secure";

    // XPath оправдан: нужна проверка по тексту; normalize-space() устойчив к пробелам
    private static final String HEADING = "xpath=//h2[normalize-space()='Secure Area']";
    // href - семантический контракт ссылки, не зависит от текста и иконок внутри
    private static final String LOGOUT_LINK = "css=a[href='/logout']";
    private static final String FLASH = "css=#flash";

    private final Locator heading;
    private final Button logoutButton;
    private final FlashBanner flash;

    public SecureAreaPage(final Page page) {
        super(page);
        heading = page.locator(HEADING);
        logoutButton = new Button(page.locator(LOGOUT_LINK), "Logout");
        flash = new FlashBanner(page.locator(FLASH), "Flash");
    }

    /**
     * Напрямую страницу не открыть (нужен логин), поэтому load() только ждёт
     * переход.
     */
    @Override
    protected void load() {
        page().waitForURL("**" + PATH);
    }

    @Override
    protected void isLoaded() {
        require(isCurrentUrlContains(PATH), "Secure Area не открыта, url: " + currentUrl());
        heading.waitFor();
    }

    public boolean isOpened() {
        return isCurrentUrlContains(PATH) && heading.isVisible();
    }

    public FlashMessage flashMessage() {
        return flash.read();
    }

    public LoginPage logout() {
        logoutButton.click();
        return new LoginPage(page()).get();
    }
}