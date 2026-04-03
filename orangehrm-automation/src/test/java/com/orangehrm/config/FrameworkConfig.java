package com.orangehrm.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;

@LoadPolicy(LoadType.MERGE)
@Sources({
    "system:properties",
    "classpath:config.properties"
})
public interface FrameworkConfig extends Config {

    @Key("base.url")
    @DefaultValue("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
    String baseUrl();

    @Key("valid.username")
    @DefaultValue("Admin")
    String validUsername();

    @Key("valid.password")
    @DefaultValue("admin123")
    String validPassword();

    @Key("invalid.username")
    @DefaultValue("wrongUser")
    String invalidUsername();

    @Key("invalid.password")
    @DefaultValue("wrongPass")
    String invalidPassword();

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("run.mode")
    @DefaultValue("headless")
    String runMode();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("20")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("reports.dir")
    @DefaultValue("reports/")
    String reportsDir();

    @Key("screenshots.dir")
    @DefaultValue("reports/screenshots/")
    String screenshotsDir();
}
