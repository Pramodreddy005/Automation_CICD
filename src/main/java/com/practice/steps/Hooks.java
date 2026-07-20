package com.practice.steps;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class Hooks {


    @After(order = 999)
    public void captureResults(Scenario scenario) throws IOException {
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return;
        }
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String scenarioName = scenario.getName().replaceAll(" ", "");
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMddHHmmSS"));
        Path targetPath = scenario.isFailed()
                ? Path.of("target/testresults/failedScreenshots", scenarioName + timeStamp + ".png")
                : Path.of("target/testresults/passedScreenshots", scenarioName + timeStamp + ".png");
        Files.createDirectories(targetPath.getParent());
        Files.copy(screenshot.toPath(), targetPath);
    }

    @After(order = 998)
    public void tearDown() {
        DriverFactory.quitDriver();
        System.out.println("Browser closed");
    }
}
